package com.eija.ui;

import com.eija.dao.CartDAO;
import com.eija.dao.ProductDAO;
import com.eija.models.cart.AccountCart;
import com.eija.models.cart.CartServices;
import com.eija.utilities.InputHelper;

import java.sql.SQLException;

public class CartUI {
    /**
     * <p>
     *     This displays the Cart UI of the current user's account.
     *     Prompts the user to select 0 to 5. Options include show items in cart,
     *     modify item quantity, remove item, redeem code, complete an order,
     *     or to return to dashboard.
     * </p>
     * @throws SQLException if there is an error during the input and cart transaction
     */
    static void selectCartAction() throws SQLException {
        while(true){
            System.out.println("\n+------------------------------------+");
            System.out.println("|       🛒 MediBuddy - Cart 🛒       |");
            System.out.println("+------------------------------------+");
            System.out.println("| 1 | ➝ Show items in cart           |");
            System.out.println("| 2 | ➝ Modify item quantity         |");
            System.out.println("| 3 | ➝ Remove an item               |");
            System.out.println("| 4 | ➝ Redeem prescription code     |");
            System.out.println("| 5 | ➝ Complete order               |");
            System.out.println("| 0 | ➝ Return to dashboard          |");
            System.out.println("+------------------------------------+");
            int input = InputHelper.getRangedInt("➡️ Enter desired action [0 - 5]: ", 0, 5);

            switch (input){
                case 0 -> {
                    System.out.println("--------------------------------------");
                    System.out.println("🔄 Returning to dashboard...");
                    return;
                }
                case 1 -> {
                    ProductDAO.loadProducts();
                    CartDAO.loadCustomerCart();
                    CartServices.showCart();
                }
                case 2 -> {
                    ProductDAO.loadProducts();
                    CartDAO.loadCustomerCart();
                    CartServices.modifyQuantity();
                }
                case 3 -> {
                    ProductDAO .loadProducts();
                    CartDAO.loadCustomerCart();
                    CartServices.removeToCart();
                }
                case 4 -> {
                    ProductDAO.loadProducts();
                    CartDAO.loadCustomerCart();
                    CartServices.redeemCode();
                }
                case 5 -> {
                    ProductDAO.loadProducts();
                    CartDAO.loadCustomerCart();
                    CartServices.completeOrder();
                }
            }
        }

    }
}
