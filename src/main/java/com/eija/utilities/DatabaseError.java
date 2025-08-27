package com.eija.utilities;

public class DatabaseError {
    /**
     * <p>
     *     Displays error message for database related issues.
     * </p>
     * @param process name of the process where the error occurred
     * @param code name of the error code that occurred
     */
    public static void showError(String process, int code){
        System.out.println("A database error has occurred");
        System.out.println(process + " : " + code);
        System.out.println("Returning...");
    }
}
