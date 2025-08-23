package com.eija.models.cart;

import java.util.ArrayList;

public class AccountCart {
    private static ArrayList<CartItem> accountCart = new ArrayList<>();
    private static float totalPrice = 0;

    public static ArrayList<CartItem> getCart(){
        return accountCart;
    }

    public static void addToCart(CartItem item){
        accountCart.add(item);
        updateTotalPrice();
    }

    public static void updateTotalPrice(){
        totalPrice = 0;
        for(CartItem item : accountCart){
            totalPrice += item.getTotalPrice();
        }
    }

    public static void removeToCart(int cartIndex){
        accountCart.remove(cartIndex);
        updateTotalPrice();
    }
    public static float getTotalPrice(){
        return totalPrice;
    }
}
