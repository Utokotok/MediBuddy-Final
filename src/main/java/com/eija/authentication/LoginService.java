package com.eija.authentication;

import com.eija.dao.AccountDAO;
import com.eija.enums.UserType;
import com.eija.utilities.InputHelper;

import java.sql.SQLException;

public class LoginService {
    /**
     * <p>
     *     This is a function calls SQLManager.getCredentials() to verify if username exists.
     *     If yes, it checks if the input username and password is a match. If yes, it calls SQLManager.getAccountInfo()
     * </p>
     * @return returns true if account is logged in, false if not
     * */
    public static UserType loginAccount() throws SQLException {
        InputHelper.flushScanner();
        System.out.println("==========================================");
        System.out.print(" ➤ Enter Username : ");
        String username = InputHelper.getValidString();
        System.out.println("==========================================");
        System.out.print(" ➤ Enter Password : ");
        String password = InputHelper.getValidString();

        if(username.startsWith("--")){
            if(AccountDAO.doctorLogin(username, username)) return UserType.DOCTOR;
            return null;
        } else{
            if(AccountDAO.authLogin(username, password)) return UserType.CUSTOMER;
            return null;
        }
    }
}
