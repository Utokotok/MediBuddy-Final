package com.eija.redeemcode;

import com.eija.dao.PrescriptionDAO;
import com.eija.models.cart.AccountCart;
import com.eija.models.cart.CartItem;
import com.eija.models.product.Product;
import com.eija.models.product.ProductCatalog;
import com.eija.models.product.ProductServices;
import com.eija.utilities.InputHelper;

import java.sql.SQLException;
import java.util.ArrayList;

public class PrescriptionServices {

    public static void addToList(Prescription prescription) throws SQLException {
        for(Product product : ProductCatalog.getProductsList()){
            ProductServices.showShortDescription(product);
        }
        System.out.println("[0] Return [0]");
        int input = InputHelper.getRangedInt("➤ Enter product ID [0 - " + ProductCatalog.getProductsList().size() + "]: ", 0, ProductCatalog.getProductsList().size());
        if(input == 0){
            System.out.println("Returning...");
            return;
        }
        System.out.println("==========================================");
        System.out.println("[0] Return [0]");
        int quantity = InputHelper.getRangedInt("➤ Enter quantity: ", 0);
        if(quantity == 0){
            System.out.println("Returning...");
            return;
        }

        if(PrescriptionDAO.encodeProduct(prescription.getCode(), new CartItem(ProductCatalog.getProductsList().get(input - 1), quantity))){
            System.out.printf("Successfully added %s - %d tablets to code %d\n", ProductCatalog.getProductsList().get(input -1).getName(), quantity, prescription.getCode());
        }else{
            System.out.println("Product already in cart");
        }
    }

    public static void createList() throws SQLException {
         for(Product product : ProductCatalog.getProductsList()){
             ProductServices.showShortDescription(product);
         }
        System.out.println("[0] Return [0]");
        int input = InputHelper.getRangedInt("➤ Enter product ID [0 - " + ProductCatalog.getProductsList().size() + "]: ", 0, ProductCatalog.getProductsList().size());
        if(input == 0){
            System.out.println("Returning...");
            return;
        }

        System.out.println("==========================================");
        System.out.println("[0] Return [0]");
        int quantity = InputHelper.getRangedInt("➤ Enter quantity: ", 0);
        if(quantity == 0){
            System.out.println("Returning...");
            return;
        }

        int code = PrescriptionDAO.generateCode();
        PrescriptionDAO.encodeProduct(code, new CartItem(ProductCatalog.getProductsList().get(input - 1), quantity));
        System.out.println("Successfully created a new prescription");
    }

    public static void removeList() throws SQLException {
        ArrayList<Integer> codeList = getCodeList();
        for(int code : codeList){
            System.out.println("[ " + code + " ]");
        }
        System.out.println("[0] Return [0]");
        int code = InputHelper.getValidProductId("➤ Enter prescription list code: ", codeList);
        if(code == 0){
            System.out.println("Returning...");
            return;
        }
        PrescriptionDAO.removePrescription(code);
        System.out.println("Successfully removed prescription code " + code);
    }

    public static void removeFromList(Prescription prescription) throws SQLException {
        int i = 1;
        for(CartItem item : prescription.getPrescriptionList()){
            System.out.printf("[%d] %s\n", i++, item.getProduct().getName());
        }
        System.out.println("[0] Return [0]");
        int index = InputHelper.getRangedInt("➤ Enter product index to remove [0 - " + prescription.getPrescriptionList().size() + " ]: ", 0, prescription.getPrescriptionList().size());
        if(index == 0){
            System.out.println("Returning...");
            return;
        }
        PrescriptionDAO.removeProduct(prescription.getCode(), prescription.getPrescriptionList().get(index - 1));
        System.out.printf("Successfully removed %s from prescription code: %d\n", prescription.getPrescriptionList().get(index - 1).getProduct().getName(), prescription.getCode());
    }

    public static void modifyQuantity(Prescription prescription) throws SQLException {
        int i = 1;
        for(CartItem item : prescription.getPrescriptionList()){
            System.out.printf("[%d] %s\n", i++, item.getProduct().getName());
        }
        System.out.println("[0] Return [0]");
        int index = InputHelper.getRangedInt("➤ Enter product index to remove [0 - " + prescription.getPrescriptionList().size() + " ]: ", 0, prescription.getPrescriptionList().size());
        if(index == 0){
            System.out.println("Returning...");
            return;
        }

        System.out.println("==========================================");
        System.out.println("[0] Return [0]");
        int quantity = InputHelper.getRangedInt("➤ Enter quantity: ", 0);
        if(quantity == 0){
            System.out.println("Returning...");
            return;
        }

        PrescriptionDAO.updateQuantity(quantity, prescription.getCode(), prescription.getPrescriptionList().get(index - 1));
        System.out.printf("%s changed quantity to %d\n", prescription.getPrescriptionList().get(index - 1).getProduct().getName(), quantity);
    }

    public static void showProducts(Prescription prescription){
        int i = 1;
        for(CartItem item : prescription.getPrescriptionList()){
            System.out.printf("[%d] %s - %d tablets\n", i, item.getProduct().getName(), item.getQuantity());
            i++;
        }
    }

    public static ArrayList<Integer> getCodeList(){
        ArrayList<Integer> codeList = new ArrayList<>();
        for(Prescription prescription : PrescriptionList.getPrescriptionList()){
            codeList.add(prescription.getCode());
        }
        return codeList;
    }

}

