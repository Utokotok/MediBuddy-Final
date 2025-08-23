package com.eija.redeemcode;

import com.eija.models.cart.CartItem;
import com.eija.models.product.Product;

import java.util.ArrayList;

public class PrescriptionList {
    private static ArrayList<Prescription> prescriptionList = new ArrayList<>();

    public static ArrayList<Prescription> getPrescriptionList(){
        return prescriptionList;
    }

    public static void clearList(){
        prescriptionList.clear();
    }

    public static void addToList(Prescription prescription){
        prescriptionList.add(prescription);
    }

    public static void removeList(int listIndex){
        prescriptionList.remove(listIndex);
    }

    public static void showList(){
        for(Prescription prescription : prescriptionList){
            System.out.printf("Redeem code: %d\n", prescription.getCode());
            for(CartItem item : prescription.getPrescriptionList()){
                System.out.println(item.getProduct().getName());
                System.out.println(item.getQuantity());
            }
        }
    }

}
