package com.eija.redeemcode;

import com.eija.dao.PrescriptionDAO;
import com.eija.dao.ProductDAO;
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
        System.out.println("\n+-------------------------------+");
        System.out.println("|     📋 Select a Product 📋    |");
        System.out.println("+-------------------------------+");
        System.out.println("| ID | Product Name             |");
        System.out.println("+-------------------------------+");

        for(Product product : ProductCatalog.getProductsList()){
            System.out.printf("| %02d | %-24s |%n",
                    product.getId(),
                    product.getName());
        }

        System.out.println("| 00 | Return                   |");
        System.out.println("+-------------------------------+");
        int input = InputHelper.getRangedInt("➡️ Enter product ID [0 - " + ProductCatalog.getProductsList().size() + "]: ", 0, ProductCatalog.getProductsList().size());
        if(input == 0){
            System.out.println("--------------------------------------");
            System.out.println("🔄 Returning...");
            return;
        }
        int quantity = InputHelper.getRangedInt("➡️ Enter quantity: ", 0);
        System.out.println("--------------------------------------");
        if(quantity == 0){
            System.out.println("🔄 Returning...");
            return;
        }

        if(PrescriptionDAO.encodeProduct(prescription.getCode(), new CartItem(ProductCatalog.getProductsList().get(input - 1), quantity))){
            System.out.println("\n-------------------------------------------------");
            System.out.println("🟢 Product successfully added to prescription 🟢");
            System.out.println("-------------------------------------------------");
            System.out.printf(" ➤ Added %s - %d tablets to code %d\n", ProductCatalog.getProductsList().get(input -1).getName(), quantity, prescription.getCode());
            System.out.println("-------------------------------------------------");
        }else{
            System.out.println("\n--------------------------------------");
            System.out.println("⚠️ Product already in prescription ⚠️");
            System.out.println("--------------------------------------");
        }
    }

    public static void createList() throws SQLException {
        ProductDAO.loadProducts();
        System.out.println("\n+-------------------------------+");
        System.out.println("|     📋 Select a Product 📋    |");
        System.out.println("+-------------------------------+");
        System.out.println("| ID | Product Name             |");
        System.out.println("+-------------------------------+");

        for(Product product : ProductCatalog.getProductsList()){
            System.out.printf("| %02d | %-24s |%n",
                    product.getId(),
                    product.getName());
         }
        System.out.println("| 00 | Return                   |");
        System.out.println("+-------------------------------+");

        int input = InputHelper.getRangedInt("➡️ Enter product ID [0 - " + ProductCatalog.getProductsList().size() + "]: ", 0, ProductCatalog.getProductsList().size());
        if(input == 0){
            System.out.println("--------------------------------------");
            System.out.println("🔄 Returning...");
            return;
        }

        int quantity = InputHelper.getRangedInt("➡️ Enter quantity: ", 0);
        if(quantity == 0){
            System.out.println("--------------------------------------");
            System.out.println("🔄 Returning...");
            return;
        }

        int code = PrescriptionDAO.generateCode();
        PrescriptionDAO.encodeProduct(code, new CartItem(ProductCatalog.getProductsList().get(input - 1), quantity));
    }

    public static void removeList() throws SQLException {
        ArrayList<Integer> codeList = getCodeList();
        System.out.println("\n--------------------------------------");
        System.out.println("   🖥 Remove a Prescription Code 🖥    ");
        System.out.println("--------------------------------------");

        for(int code : codeList){
            System.out.println("| " + code + " | Code " + code);
        }

        System.out.println("| 0 | Return");
        System.out.println("--------------------------------------");
        int code = InputHelper.getValidProductId("➡️ Enter prescription list code: ", codeList);
        System.out.println("--------------------------------------");

        if(code == 0){
            System.out.println("🔄 Returning...");
            return;
        }
        PrescriptionDAO.removePrescription(code);
        System.out.println("\n-----------------------------------------------");
        System.out.println("🟢 Successfully removed prescription code " + code + " 🟢");
        System.out.println("-----------------------------------------------");
    }

    public static void removeFromList(Prescription prescription) throws SQLException {
        int i = 1;
        System.out.println("\n+------------------------------------+");
        System.out.println("|  🔍 Select a Product to Remove 🔍  |");
        System.out.println("+------------------------------------+");
        System.out.println("| ID | Product Name                  |");
        System.out.println("+------------------------------------+");

        for(CartItem item : prescription.getPrescriptionList()){
            System.out.printf("| %02d | %-24s      |%n",
                    i++,
                    item.getProduct().getName());
        }

        System.out.println("| 00 | Return                        |");
        System.out.println("+------------------------------------+");
        int index = InputHelper.getRangedInt("➡️ Enter product index to remove [0 - " + prescription.getPrescriptionList().size() + " ]: ", 0, prescription.getPrescriptionList().size());
        if(index == 0){
            System.out.println("🔄 Returning...");
            return;
        }
        PrescriptionDAO.removeProduct(prescription.getCode(), prescription.getPrescriptionList().get(index - 1));
        System.out.println("\n--------------------------------------------");
        System.out.printf("🟢 Successfully removed %s 🟢\n", prescription.getPrescriptionList().get(index - 1).getProduct().getName());
        System.out.println("--------------------------------------------");
    }

    public static void modifyQuantity(Prescription prescription) throws SQLException {
        int i = 1;
        System.out.println("\n+-------------------------------+");
        System.out.println("|     📋 Select a Product 📋    |");
        System.out.println("+-------------------------------+");
        System.out.println("| ID | Product Name             |");
        System.out.println("+-------------------------------+");

        for(CartItem item : prescription.getPrescriptionList()){
            System.out.printf("| %02d | %-24s |%n",
                    i++,
                    item.getProduct().getName());
        }

        System.out.println("| 00 | Return                   |");
        System.out.println("+-------------------------------+");
        int index = InputHelper.getRangedInt("➡️ Enter product index to modify [0 - " + prescription.getPrescriptionList().size() + " ]: ", 0, prescription.getPrescriptionList().size());
        if(index == 0){
            System.out.println("+-------------------------------+");
            System.out.println("🔄 Returning...");
            return;
        }

        int quantity = InputHelper.getRangedInt("➡️ Enter quantity: ", 0);
        System.out.println("---------------------------------");
        if(quantity == 0){
            System.out.println("+-------------------------------+");
            System.out.println("🔄 Returning...");
            return;
        }

        PrescriptionDAO.updateQuantity(quantity, prescription.getCode(), prescription.getPrescriptionList().get(index - 1));
        System.out.println("---------------------------------");
        System.out.printf(" 🟢 %s changed quantity to %d 🟢\n", prescription.getPrescriptionList().get(index - 1).getProduct().getName(), quantity);
        System.out.println("---------------------------------");
    }

    public static void showProducts(Prescription prescription){
        System.out.println("+--------------------------------------------+");
        System.out.println("| # | Product Name             | Tablets     |");
        System.out.println("+--------------------------------------------+");
        int i = 1;

        for(CartItem item : prescription.getPrescriptionList()){
            System.out.printf("| %d | %-24s | %04d tablets |\n",
                    i,
                    item.getProduct().getName(),
                    item.getQuantity());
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

