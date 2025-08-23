package com.eija.ui;

import com.eija.dao.ProductDAO;
import com.eija.utilities.InputHelper;

import java.sql.SQLException;

public class DoctorUI {
    static void dashBoard() throws SQLException {
        while(true){
            System.out.println("==========================================");
            System.out.println("    \uD83C\uDFE5Welcome to MediBuddy");
            System.out.println("==========================================");
            System.out.println(" [1] Products [1]");
            System.out.println(" [2] Create prescription code [2]");
            System.out.println(" [3] Account Details [3]");
            System.out.println(" [0] Log out [0]");
            System.out.println("==========================================");

            int input = InputHelper.getRangedInt("➤ Enter desired page [0 - 3]: ", 0, 3);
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
                    System.out.println("Account successfully logged out");
                    return;
                }
            }
        }
    }
}
