package com.eija.models.cart;

import com.eija.dao.CartDAO;
import com.eija.dao.ProductDAO;
import com.eija.models.account.CustomerAccount;
import com.eija.models.product.Product;
import com.eija.models.product.ProductCatalog;
import com.eija.utilities.InputHelper;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.InputMismatchException;

/**
 * The {@code CartServices} class provides higher-level operations
 * for managing the shopping cart, including adding products, modifying
 * quantities, removing items, redeeming codes, and completing orders.
 */

public class CartServices {
    /**
     * <p>
     *     Add a product to cart
     * </p>
     * @param product Product class of product to add to cart
     * */
    public static void addToCart(Product product) throws SQLException {
        //Checks if product is already in cart
        for(int i = 0; i < AccountCart.getCart().size(); i++){
            if(AccountCart.getCart().get(i).getProduct().equals(product)){
                System.out.println("\n--------------------------------------");
                System.out.printf("  ⚠️ %s already in cart ⚠️\n", product.getName());
                System.out.println("--------------------------------------");
                return;
            }
        }

        //Adds to accountCart and modifies quantity
        AccountCart.addToCart(new CartItem(product, 1));
        if(CartDAO.addToCart(product.getId())){
            modifyQuantity(AccountCart.getCart().size());
        } else{
            System.out.println("\n--------------------------------------");
            System.out.println("    ⚠️ Product already in cart ⚠️" );
            System.out.println("--------------------------------------");
        }
    }

    /**
     * Modifies the quantity of a product in the cart.
     * <p>
     * Prompts the user to select a product from the cart and enter a new quantity.
     * </p>
     *
     * @throws SQLException if a database error occurs
     */
    public static void modifyQuantity() throws SQLException {
        int cartIndex = getCartIndex();
        if(cartIndex == 0){
            System.out.println("--------------------------------------");
            System.out.println("🔄 Returning...");
            return;
        }
        int stock = AccountCart.getCart().get(cartIndex - 1).getProduct().getStocks();
        int inputQuantity = InputHelper.getRangedInt("➡️ Enter order quantity [1 - " + stock + "]: ", 0, stock);
        System.out.println("--------------------------------------");
        if(inputQuantity == 0){
            System.out.println("🔄 Returning...");
            return;
        } else {
            System.out.println("\n--------------------------------------");
            System.out.println("   🟢 Quantity Has Been Updated 🟢");
            System.out.println("--------------------------------------");

        }
        CartDAO.updateQuantity(AccountCart.getCart().get(cartIndex - 1).getProduct().getId(), inputQuantity);
    }

    /**
     * Removes a product from the customer's cart.
     * <p>
     * Prompts the user to select a product from the cart to remove.
     * Updates both the local cart and the database.
     * </p>
     *
     * @throws SQLException if a database error occurs
     */
    public static void removeToCart() throws SQLException {
        int cartIndex = getCartIndex();
        if(cartIndex == 0){
            System.out.println("--------------------------------------");
            System.out.println("🔄 Returning...");
            return;
        } else {
            System.out.println("\n--------------------------------------");
            System.out.println("  🟢 Product Successfully Removed 🟢");
            System.out.println("--------------------------------------");
        }
        CartDAO.removeToCart(AccountCart.getCart().get(cartIndex - 1).getProduct().getId());
        AccountCart.removeToCart(cartIndex - 1);
    }

    /**
     * <p>
     *     Outputs all items from customerCart
     * </p>
     * */
    public static void showCart(){
        if(AccountCart.getCart().isEmpty()){
            System.out.println("\n--------------------------------------");
            System.out.println("          🛒 Cart is empty 🛒");
            System.out.println("--------------------------------------");
            return;
        }

        System.out.println("\n+------------------------------------+");
        System.out.println("|       🛒 Cart Information 🛒       |");
        System.out.println("+------------------------------------+");
        for(CartItem item : AccountCart.getCart()){
            int productId = item.getProduct().getId();
            String productName = item.getProduct().getName();
            System.out.printf(" ➤ Product ID  : %s\n", productId);
            System.out.printf(" ➤ Name        : %s\n", productName);
            System.out.printf(" ➤ Quantity    : %d\n", item.getQuantity());
            System.out.printf(" ➤ Price       : P%.2f\n", item.getTotalPrice());
            System.out.println("--------------------------------------");
        }
        System.out.printf(" 🧾 Total price : P%.2f\n", AccountCart.getTotalPrice());
    }

    /**
     * Redeems a prescription code to add all associated products to the customer's cart.
     *
     * @throws SQLException if a database error occurs
     */
    public static void redeemCode() throws SQLException {
        System.out.println("--------------------------------------");
        int code = InputHelper.getRangedInt("➡️ Enter prescription code: ", 0);

        System.out.println("\n+--------------------------------------+");
        System.out.println("|     ℹ️ Redeem Information ℹ️         |");
        System.out.println("+--------------------------------------+");
        System.out.println("| Product Name             | Quantiy   |");
        System.out.println("+------------------------------------- +");


        if(code == 0) return;

        if(CartDAO.verifyRedeemCode(code)){
            System.out.println("+--------------------------------------+");
            System.out.println("   🟢 Successfully redeemed code 🟢");
            System.out.println("+--------------------------------------+");
        }else{
            System.out.println("\n--------------------------------------");
            System.out.println("       ⚠️ Code does not exist ⚠️");
            System.out.println("--------------------------------------");
        }

    }

    /**
     * <p>
     *      This inputs the products in the redeem code into the cart
     * </p>
     * @param result the ResultSet containing product_id and quantity columns
     * @throws SQLException if there is an error in the connection with the database.
     */
    public static void encodeRedeemCode(ResultSet result) throws SQLException {
        do{
            redeemAddToCart(ProductCatalog.getProductsList().get(result.getInt("product_id") - 1), result.getInt("quantity"));
        }while(result.next());
    }

    /**
     * <p>
     *      Complete the order of the customer by validating the stocks of the product
     *</p>
     *
     * @throws SQLException if there is an error during the cart operations or in the connection with the database.
     */
    public static void completeOrder() throws SQLException {
        //Checks if any of the item in cart has higher order quantity than stocks

        for (CartItem item : AccountCart.getCart()) {
            int stocks = item.getProduct().getStocks();
            int quantity = item.getQuantity();
            if (stocks < quantity) {
                System.out.println("\n+------------------------------------+");
                System.out.println("|   ⚠️ Please modify your cart ⚠️   |");
                System.out.println("+------------------------------------+");
                System.out.println("|Order quantity is higher than stocks|");
                System.out.println("+------------------------------------+");

                System.out.printf(" ➤ Product name: %s\n", item.getProduct().getName());
                System.out.printf(" ➤ Available stocks: %d\n", stocks);
                System.out.printf(" ➤ Order quantity: %d\n", quantity);
                System.out.println("--------------------------------------");
                return;
            }
        }

        for (CartItem item : AccountCart.getCart()) {
            CartDAO.removeToCart(item.getProduct().getId());
            int stocks = item.getProduct().getStocks();
            int productId = item.getProduct().getId();
            int quantity = item.getQuantity();
            ProductDAO.reduceStocks(productId, quantity, stocks);
        }

        if(AccountCart.getCart().isEmpty()){
            System.out.println("\n--------------------------------------");
            System.out.println("         ⚠️ Cart is empty ⚠️         ");
            System.out.println("        Cannot Complete Order!        ");
            System.out.println("--------------------------------------");

        } else {
            System.out.println("\n+------------------------------------+");
            System.out.println("|       ✅ Congratulations! ✅       |");
            System.out.println("+------------------------------------+");
            System.out.println(" ➤ Your order is confirmed!");
            System.out.printf(" ➤ It will soon arrive at: %s%n", CustomerAccount.getAddress());
            System.out.printf(" ➤ Please prepare: P%.2f%n", AccountCart.getTotalPrice());
            System.out.println("+------------------------------------+");
        }
    }

    /**
     * Adds items from a redeemed prescription code to the local cart.
     * <p>
     * If the product already exists, increments the quantity.
     * Updates both the local cart and database.
     * </p>
     *
     * @param product  the product to add
     * @param quantity the quantity to add
     * @throws SQLException if a database error occurs
     */
    private static void redeemAddToCart(Product product, int quantity) throws SQLException {

        for(CartItem item : AccountCart.getCart()){
            if(item.getProduct().equals(product)){
                System.out.printf(" ➤ %s already in cart!\n", product.getName());
                System.out.printf(" + Adding %d tablets to order quantity instead...\n", quantity);
                System.out.println("------------------------------------------");
                item.modifyQuantity(product.getId(), item.getQuantity() + quantity);
                return;
            }
        }

        //Add to local cart
        AccountCart.addToCart(new CartItem(product, quantity));
        //Modify quantity
        System.out.printf("| %-24s |%04d pc(s) |\n", product.getName(), quantity);
        CartDAO.addToCart(product.getId());
        AccountCart.getCart().getLast().modifyQuantity(product.getId(), quantity);
    }

    /**
     * <p>
     *      Display the contents of the cart with item details
     *
     *      If the cart is empty, 'cart is empty' is printed.
     *      Else, each item with its details and index will be listed
     * </p>
     * @return the index selected by the user
     */
    private static int getCartIndex(){
        int cartIndex = 1;
        if(AccountCart.getCart().isEmpty()){
            System.out.println("\n--------------------------------------");
            System.out.println("          🛒 Cart is empty 🛒");
            System.out.println("--------------------------------------");
        } else{
            System.out.println("\n+------------------------------------+");
            System.out.println("|          🛒 Modify Cart 🛒         |");
            System.out.println("+------------------------------------+");
            for(CartItem item : AccountCart.getCart()){
                System.out.printf(" ➤ Cart item number : %s\n", cartIndex);
                System.out.printf(" ➤ Product name     : %s\n", item.getProduct().getName());
                System.out.printf(" ➤ Quantity         : %d\n", item.getQuantity());
                System.out.printf(" ➤ Price            : %.2f\n", item.getTotalPrice());
                System.out.println("--------------------------------------");
                cartIndex++;
            }
        }
        System.out.println("| 0 | Return to cart");
        return InputHelper.getRangedInt("➡️ Enter cart ID [0 - " + AccountCart.getCart().size() + "]: ", 0, AccountCart.getCart().size());
    }

    /**
     * Modifies the quantity of a product at a given index in the cart.
     * <p>
     * Updates both the local cart and the database.
     * </p>
     *
     * @param cartIndex the index of the cart item to modify
     * @throws SQLException if a database error occurs
     */
    private static void modifyQuantity(int cartIndex) throws SQLException {
        int stock = AccountCart.getCart().get(cartIndex - 1).getProduct().getStocks();
        int inputQuantity = InputHelper.getRangedInt("➡️  Enter order quantity [0 - " + stock + "]: ", 0, stock);
        System.out.println("------------------------------------------");
        if(inputQuantity == 0){
            System.out.println("🔄 Returning...");
            return;
        }
        CartDAO.updateQuantity(AccountCart.getCart().get(cartIndex - 1).getProduct().getId(), inputQuantity);
        System.out.println("\n------------------------------------------");
        System.out.printf("     🟢 %s - %d tablets 🟢\n", AccountCart.getCart().get(cartIndex - 1).getProduct().getName(), inputQuantity);
        System.out.println("    tablets successfully added to cart");
        System.out.println("------------------------------------------");
    }
}
