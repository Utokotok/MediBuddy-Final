package com.eija.ui;

import com.eija.dao.ProductDAO;
import com.eija.utilities.InputHelper;

import java.sql.SQLException;

public class CustomerUI {

    /**
     * <p>
     *     This displays the dashboard of 'MediBuddy'.
     *     Users are prompted to select 0 to 3.
     *     Options include: Products, Cart, Account details, and log out
     * </p>
     * @throws SQLException if there is an error with the database or loading products, cart, and account details
     */
    static void dashBoard() throws SQLException {
        while(true){
            System.out.println("\n+------------------------------------+");
            System.out.println("|     🏨 Welcome to MediBuddy 🏨     |");
            System.out.println("+------------------------------------+");
            System.out.println("| 1 | Products                       |");
            System.out.println("| 2 | Cart                           |");
            System.out.println("| 3 | Account Details                |");
            System.out.println("| 0 | Log out                        |");
            System.out.println("+------------------------------------+");

            int input = InputHelper.getRangedInt("➡️ Enter desired page [0 - 3]: ", 0, 3);
            switch (input) {
                case 1 -> {
                    ProductDAO.loadProducts();
                    ShopUI.selectType();
                }
                case 2 -> {
                    CartUI.selectCartAction();
                }
                case 3 -> {
                    AccountUI.showAccountDetails();
                }
                case 0 -> {
                    System.out.println("------------------------------------------");
                    System.out.println("🟢 Account successfully logged out");
                    return;
                }
            }
        }
    }

}
