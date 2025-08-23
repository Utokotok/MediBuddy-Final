package com.eija.ui;

import com.eija.dao.CartDAO;
import com.eija.dao.ProductDAO;
import com.eija.models.cart.AccountCart;
import com.eija.models.cart.CartServices;
import com.eija.utilities.InputHelper;

import java.sql.SQLException;

public class CartUI {
    static void selectCartAction() throws SQLException {
        while(true){
            System.out.println("==========================================");
            System.out.println("         \uD83C\uDFE5 MediBuddy - Cart");
            System.out.println("==========================================");
            System.out.println("[1] Show items in cart [1]");
            System.out.println("[2] Modify item quantity [2]");
            System.out.println("[3] Remove an item [3]");
            System.out.println("[4] Reedem prescription code [4]");
            System.out.println("[5] Complete order [5]");
            System.out.println("[0] Return to dashboard [0]");

            int input = InputHelper.getRangedInt("➤ Enter desired action [0 - 5]: ", 0, 5);

            switch (input){
                case 0 -> {
                    System.out.println("Returning to dashboard...");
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
