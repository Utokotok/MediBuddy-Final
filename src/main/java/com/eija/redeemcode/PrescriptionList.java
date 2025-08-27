package com.eija.redeemcode;

import com.eija.models.cart.CartItem;
import com.eija.models.product.Product;

import java.util.ArrayList;
/**
 * Represents a global list of all prescriptions.
 * Provides methods to manage prescriptions and display their contents.
 */
public class PrescriptionList {
    /**
     * <p>
     *     static list that stores prescriptions
     * </p>
     */
    private static ArrayList<Prescription> prescriptionList = new ArrayList<>();

    /**
     * <p>
     *     Returns the current list of prescription
     * </p>
     * @return list of prescription objects
     */
    public static ArrayList<Prescription> getPrescriptionList(){
        return prescriptionList;
    }

    /**
     * <p>
     *     Clears the prescription in the list
     * </p>
     */
    public static void clearList(){
        prescriptionList.clear();
    }

    /**
     * <p>
     *     Adds a prescription to the prescription list
     * </p>
     * @param prescription the prescription to be added
     */
    public static void addToList(Prescription prescription){
        prescriptionList.add(prescription);
    }

}
