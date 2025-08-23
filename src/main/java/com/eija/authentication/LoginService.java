package com.eija.authentication;

import com.eija.dao.AccountDAO;
import com.eija.utilities.InputHelper;

import java.sql.Connection;
import java.sql.SQLException;

public class LoginService {
    /**
     * <p>
     *     This is a function calls SQLManager.getCredentials() to verify if username exists.
     *     If yes, it checks if the input username and password is a match. If yes, it calls SQLManager.getAccountInfo()
     * </p>
     * @return returns true if account is logged in, false if not
     * */
    public static boolean loginAccount() throws SQLException {
        InputHelper.flushScanner();
        System.out.println("==========================================");
        System.out.print(" ➤ Enter Username : ");
        String username = InputHelper.getValidString();
        System.out.println("==========================================");
        System.out.print(" ➤ Enter Password : ");
        String password = InputHelper.getValidString();

        return AccountDAO.authLogin(username, password);
    }
}
