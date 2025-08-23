package com.eija.exceptions;

public class NotEnoughStocks extends RuntimeException {
    public NotEnoughStocks() {
        super("Input quantity less than the current stocks");
    }
}
