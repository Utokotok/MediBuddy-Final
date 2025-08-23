package com.eija.redeemcode;

import com.eija.models.cart.CartItem;
import com.eija.models.product.Product;

import java.util.ArrayList;

public class PrescriptionList {
    private static ArrayList<CartItem> prescriptionList;
    
    static public void clearList(){
        prescriptionList.clear();
    }

    public static ArrayList<CartItem> getPrescriptionList(){
        return prescriptionList;
    }

    static public void addToList(CartItem item){
        prescriptionList.add(item);
    }

    static public void removeToList(CartItem item){
        prescriptionList.add(item);
    }

    static public void changeQuantity(int cartIndex, int quantity){
        prescriptionList.get(cartIndex - 1).changeQuantity(quantity);
    }
}
