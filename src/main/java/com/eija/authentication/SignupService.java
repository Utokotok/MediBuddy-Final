package com.eija.authentication;

import com.eija.dao.AccountDAO;
import com.eija.utilities.InputHelper;
import com.eija.exceptions.InvalidAge;
import com.eija.exceptions.InvalidPhoneNumber;

import java.sql.SQLException;
import java.util.InputMismatchException;

public class SignupService {
    /**
     * <p>
     *     This is a function used to create new account. If all inputs are correct, it calls SQLManager.saveAccount()
     * </p>
     * @return returns true if account is created and saved to the database
     * */
    public static boolean createAccount() throws SQLException {
        InputHelper.flushScanner();
        System.out.println("--------------------------------------");
        System.out.println("   >>> Please Fill out the Form <<<   ");
        System.out.print(" ➤ Enter Username  : ");
        String username = InputHelper.getValidString();
        System.out.print(" ➤ Enter Password  : ");
        String password = InputHelper.getValidString();
        System.out.print(" ➤ Enter Full name : ");
        String fullName = InputHelper.getValidString();

        int age;
        try{
            age = InputHelper.getValidInt(" ➤ Enter Your Age  : ");
            if (age == -1) {
                System.out.println("\n--------------------------------------");
                System.out.println("  ⚠️ Account creation terminated ⚠️");
                System.out.println("--------------------------------------");
                return false;
            }
            if(age < 18) throw new InvalidAge();
        } catch (InvalidAge e) {
            System.out.println("--------------------------------------");
            System.out.println(e.getMessage());
            System.out.println("\n--------------------------------------");
            System.out.println("  ⚠️ Account creation terminated ⚠️");
            System.out.println("--------------------------------------");
            return false;
        }

        System.out.print(" ➤ Enter Address   : ");
        InputHelper.flushScanner();
        String address = InputHelper.getValidString();

        String phoneNum;
        try{
            System.out.print(" ➤ Enter Phone No  : +639");
            phoneNum = InputHelper.getValidString();
            if(!phoneNum.matches("\\d{9}")) throw new InvalidPhoneNumber();
        } catch (InvalidPhoneNumber e){
            System.out.println("--------------------------------------");
            System.out.println(e.getMessage());
            System.out.println("\n--------------------------------------");
            System.out.println("  ⚠️ Account creation terminated ⚠️");
            System.out.println("--------------------------------------");
            return false;
        }
        return AccountDAO.saveNewAccount(username, password, fullName, age, address, phoneNum);
    }
}
