package com.eija.ui;

import com.eija.authentication.LoginService;
import com.eija.authentication.SignupService;
import com.eija.enums.UserType;
import com.eija.utilities.InputHelper;

import java.sql.SQLException;

public class AuthUI {
    /**
     * <p>This function makes user select from either logging in or signing up an ccount</p>
     * */
    public static void loginOrSignup() throws SQLException {
        while (true) {
            System.out.println("==========================================");
            System.out.println("    \uD83C\uDFE5Welcome to MediBuddy");
            System.out.println("==========================================");
            System.out.println("  [1] Log in [1]");
            System.out.println("  [2] Sign up [2]");
            System.out.println("  [0] Exit program [0]");
            System.out.println("==========================================");

            int input = InputHelper.getRangedInt("➤ Select desired action [0 - 2]: ", 0, 2);

            switch (input) {
                case 1 -> {
                    UserType userType = LoginService.loginAccount();
                    if (userType == UserType.CUSTOMER) {
                        CustomerUI.dashBoard();
                    }else if(userType == UserType.DOCTOR){
                        DoctorUI.dashBoard();
                    }else{
                        System.out.println("==========================================");
                        System.out.println("Invalid login credentials.");
                    }
                }
                case 2 -> {
                    if (SignupService.createAccount()){
                        System.out.println("==========================================");
                        System.out.println("Account registered successfully.");
                        System.out.println("Redirecting you to main menu");
                    } else {
                        System.out.println("==========================================");
                        System.out.println("Error in registering a new account. Please try again.");
                    }
                }
                case 0 -> {
                    System.out.println("Thank you for using MediBuddy! Exiting...");
                    return;
                }
            }
        }

    }
}
