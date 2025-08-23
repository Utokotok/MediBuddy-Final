package com.eija.utilities;

public class DatabaseError {
    public static void showError(String process, int code){
        System.out.println("A database error has occured");
        System.out.println(process + " : " + code);
        System.out.println("Returning...");
    }
}
