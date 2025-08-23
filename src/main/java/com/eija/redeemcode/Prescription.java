package com.eija.redeemcode;

import com.eija.models.cart.CartItem;

import java.util.ArrayList;

public class Prescription {
    private ArrayList<CartItem> prescriptionList;
    private int code;

    public Prescription(ArrayList<CartItem> prescriptionList, int code){
        this.prescriptionList = prescriptionList;
        this.code = code;
    }

    public void clearList(){
        prescriptionList.clear();
    }

    public ArrayList<CartItem> getPrescriptionList(){
        return prescriptionList;
    }

    public void addToList(CartItem item){
        prescriptionList.add(item);
    }

    public void removeToList(CartItem item){
        prescriptionList.add(item);
    }

    public void changeQuantity(int cartIndex, int quantity){
        prescriptionList.get(cartIndex - 1).changeQuantity(quantity);
    }

    public int getCode(){
        return code;
    }
}
