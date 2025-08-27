package com.eija;

import com.eija.ui.AuthUI;

import java.sql.SQLException;

/**
 * Entry point for the MediBuddy application.
 * Starts the program by invoking the authentication UI.
 */
public class MediBuddyRunner {
    /**
     * <p>
     *     Main starting point of the 'MediBuddy'
     * </p>
     * @param args command-line
     * @throws SQLException if there is a database error during authentication
     */
    public static void main(String args[]) throws SQLException {
        AuthUI.loginOrSignup();
    }
}