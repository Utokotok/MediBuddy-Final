package com.eija.exceptions;

public class InvalidAge extends Exception{
    public InvalidAge(){
        super(">>> You must be a year or above to create an account <<<");
    }
}