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
                System.out.printf("%s already in cart!\n", product.getName());
                return;
            }
        }

        //Adds to accountCart and modifies quantity
        AccountCart.addToCart(new CartItem(product, 1));
        if(CartDAO.addToCart(product.getId())){
            modifyQuantity(AccountCart.getCart().size());
        } else{
            System.out.println("Product already in cart");
        }


    }


    public static void modifyQuantity() throws SQLException {
        int cartIndex = getCartIndex();
        if(cartIndex == 0){
            System.out.println("==========================================");
            System.out.println("Returning...");
            return;
        }
        int stock = AccountCart.getCart().get(cartIndex - 1).getProduct().getStocks();
        int inputQuantity = InputHelper.getRangedInt("➤ Enter order quantity [0 - " + stock + "]: ", 0, stock);
        if(inputQuantity == 0){
            System.out.println("==========================================");
            System.out.println("Returning...");
            return;
        }
        CartDAO.updateQuantity(AccountCart.getCart().get(cartIndex - 1).getProduct().getId(), inputQuantity);
    }

    /**
     * <p>
     *     Call to remove an item from customerCart
     * </p>
     * */
    public static void removeToCart() throws SQLException {
        int cartIndex = getCartIndex();
        if(cartIndex == 0){
            System.out.println("==========================================");
            System.out.println("Returning...");
            return;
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
            System.out.println("==========================================");
            System.out.println("Cart is empty");
            return;
        }
        for(CartItem item : AccountCart.getCart()){
            int productId = item.getProduct().getId();
            String productName = item.getProduct().getName();
            System.out.println("==========================================");
            System.out.printf("ID: %s\n", productId);
            System.out.printf("Name: %s\n", productName);
            System.out.printf("Quantity: %d\n", item.getQuantity());
            System.out.printf("Price: P%.2f\n", item.getTotalPrice());
        }
        System.out.println("==========================================");
        System.out.printf("Total price: P%.2f\n", AccountCart.getTotalPrice());
    }

    /**
     * <p>Used to redeem code and add all products to customerCart</p>
     * */
    public static void redeemCode() throws SQLException {
        System.out.println("==========================================");
        int code = InputHelper.getRangedInt("➤ Enter prescription code: ", 0);
        if(code == 0) return;

        if(CartDAO.verifyRedeemCode(code)){
            System.out.println("Successfully redeemed code");
        }else{
            System.out.println("Code does not exist");
        }

    }

    public static void encodeRedeemCode(ResultSet result) throws SQLException {
        do{
            redeemAddToCart(ProductCatalog.getProductsList().get(result.getInt("product_id") - 1), result.getInt("quantity"));
        }while(result.next());
    }

    public static void completeOrder() throws SQLException {
        //Checks if any of the item in cart has higher order quantity than stocks
        for (CartItem item : AccountCart.getCart()) {
            int stocks = item.getProduct().getStocks();
            int quantity = item.getQuantity();
            if (stocks < quantity) {
                System.out.println("Order quantity is higher than stocks. Please modify your cart");
                System.out.printf("Product name: %s\n", item.getProduct().getName());
                System.out.printf("Available stocks: %d\n", stocks);
                System.out.printf("Order quantity: %d\n", quantity);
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

        System.out.println("==========================================");
        System.out.printf("Congratulations, your order will soon arrive at your address: %s\n", CustomerAccount.getAddress());
        System.out.printf("Please prepare an amount of: P%.2f\n", AccountCart.getTotalPrice());
    }

    /**
     * <p>
     *     Handles adding items from redeem code. Increments quantity if product is already at cart.
     * </p>
     * @param product product to add
     * @param quantity how much to add
     * */
    private static void redeemAddToCart(Product product, int quantity) throws SQLException {
        for(CartItem item : AccountCart.getCart()){
            if(item.getProduct().equals(product)){
                System.out.printf("%s already in cart!\n", product.getName());
                System.out.printf("Trying to add %d tablets to order quantity instead...\n", quantity);
                item.modifyQuantity(item.getQuantity() + quantity);
                return;
            }
        }

        //Add to local cart
        AccountCart.addToCart(new CartItem(product, quantity));
        //Modify quantity
        System.out.printf("Adding %s - %d tablets to cart...\n", product.getName(), quantity);
        CartDAO.addToCart(product.getId());
        AccountCart.getCart().getLast().modifyQuantity(quantity);
    }

    private static int getCartIndex(){
        int cartIndex = 1;
        if(AccountCart.getCart().isEmpty()){
            System.out.println("==========================================");
            System.out.println("Cart is empty");
        } else{
            for(CartItem item : AccountCart.getCart()){
                System.out.println("==========================================");
                System.out.printf("[%s] Cart item number [%s]\n", cartIndex, cartIndex);
                System.out.printf("Product name: %s\n", item.getProduct().getName());
                System.out.printf("Quantity: %d\n", item.getQuantity());
                System.out.printf("Price: %.2f\n", item.getTotalPrice());
                cartIndex++;
            }
        }
        System.out.println("==========================================");
        System.out.println("[0] Return to cart [0]");
        return InputHelper.getRangedInt("➤ Enter cart ID [0 - " + AccountCart.getCart().size() + "]: ", 0, AccountCart.getCart().size());
    }

    /**
     * <p>
     *     Call to modify quantity of product from customerCart arraylist
     * </p>
     * @param cartIndex index of product from customerCart
     * */
    private static void modifyQuantity(int cartIndex) throws SQLException {
        int stock = AccountCart.getCart().get(cartIndex - 1).getProduct().getStocks();
        int inputQuantity = InputHelper.getRangedInt("➤ Enter order quantity [0 - " + stock + "]: ", 0, stock);
        if(inputQuantity == 0){
            System.out.println("Returning...");
            return;
        }
        CartDAO.updateQuantity(AccountCart.getCart().get(cartIndex - 1).getProduct().getId(), inputQuantity);
        System.out.printf("%s - %d tablets successfully added to cart\n", AccountCart.getCart().get(cartIndex - 1).getProduct().getName(), inputQuantity);
    }
}
