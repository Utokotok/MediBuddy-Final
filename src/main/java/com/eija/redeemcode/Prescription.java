package com.eija.redeemcode;

import com.eija.models.cart.CartItem;

import java.util.ArrayList;

/**
 * <p>
 *     Contains the list of cart item and its code
 * </p>
 */
public class Prescription {
    private ArrayList<CartItem> prescriptionList;
    private int code;

    /**
     * <p>
     *     Constructor for prescription
     * </p>
     * @param prescriptionList list of cart item object include in the prescriptions
     * @param code product code connected with the prescription
     */
    public Prescription(ArrayList<CartItem> prescriptionList, int code){
        this.prescriptionList = prescriptionList;
        this.code = code;
    }

    /**
     * <p>
     *     Returns all current list in the prescription
     * </p>
     * @return the prescription list
     */
    public ArrayList<CartItem> getPrescriptionList(){
        return prescriptionList;
    }

    public int getCode(){
        return code;
    }
}
