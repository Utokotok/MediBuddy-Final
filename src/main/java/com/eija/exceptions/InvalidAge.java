package com.eija.exceptions;

public class InvalidAge extends Exception{

    public InvalidAge(){
        super("⚠️ You must be 18 years or above to create an account ⚠️");
    }
}