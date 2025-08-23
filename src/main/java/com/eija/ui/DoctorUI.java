package com.eija.ui;

import com.eija.dao.ProductDAO;
import com.eija.dao.PrescriptionDAO;
import com.eija.models.product.ProductServices;
import com.eija.redeemcode.Prescription;
import com.eija.redeemcode.PrescriptionList;
import com.eija.redeemcode.PrescriptionServices;
import com.eija.utilities.InputHelper;

import java.sql.SQLException;

public class DoctorUI {
    public static void dashBoard() throws SQLException {
        while(true){
            System.out.println("==========================================");
            System.out.println("    \uD83C\uDFE5Welcome to MediBuddy");
            System.out.println("==========================================");
            System.out.println(" [1] Show prescriptions [1]");
            System.out.println(" [2] Create new prescription [2]");
            System.out.println(" [3] Remove a prescription [3]");
            System.out.println(" [0] Log out [0]");
            System.out.println("==========================================");

            int input = InputHelper.getRangedInt("➤ Enter desired action [0 - 1]: ", 0, 3);

            switch (input) {
                case 1 -> {
                    ProductDAO.loadProducts();
                    PrescriptionDAO.loadPrescriptionList();
                    selectPrescription();
                }
                case 2 -> {
                    ProductDAO.loadProducts();
                    PrescriptionDAO.loadPrescriptionList();
                    PrescriptionServices.createList();
                }
                case 3 -> {
                    ProductDAO.loadProducts();
                    PrescriptionDAO.loadPrescriptionList();
                    if(PrescriptionList.getPrescriptionList().isEmpty()){
                        System.out.println("You do not have any prescription list");
                        continue;
                    }
                    PrescriptionServices.removeList();
                }
                case 0 -> {
                    System.out.println("Account successfully logged out");
                    return;
                }
            }

        }
    }

    private static void selectPrescription() throws SQLException {
        while(true){
            PrescriptionDAO.loadPrescriptionList();
            if(PrescriptionList.getPrescriptionList().isEmpty()){
                System.out.println("You do not have any prescription list, returning");
                return;
            }

            System.out.println("==========================================");
            System.out.println("    \uD83C\uDFE5Welcome to MediBuddy");
            System.out.println("==========================================");
            int i = 1;
            for(Prescription prescription : PrescriptionList.getPrescriptionList()){
                System.out.println("     [" + i  + "]");
                i++;
            }
            System.out.println(" [0] Return [0]");
            System.out.println("==========================================");
            int input = InputHelper.getRangedInt("➤ Select a prescription [0 - " + i + "]: ", 0, i);
            if(input == 0){
                System.out.println("Returning...");
                return;
            }
            prescriptionMenu(input);
        }

    }

    private static void prescriptionMenu(int index) throws SQLException {
        while(true){
            PrescriptionDAO.loadPrescriptionList();
            if(PrescriptionList.getPrescriptionList().isEmpty()){
                System.out.println("You do not have any prescription list, returning");
                return;
            }

            System.out.println("==========================================");
            System.out.printf("    \uD83C\uDFE5Prescription Code: %d\n", PrescriptionList.getPrescriptionList().get(index - 1).getCode());
            System.out.println("==========================================");
            PrescriptionServices.showProducts(PrescriptionList.getPrescriptionList().get(index - 1));

            System.out.println("==========================================");
            System.out.println(" [1] Add product [1]");
            System.out.println(" [2] Modify quantity [2]");
            System.out.println(" [3] Remove product [3]");
            System.out.println(" [0] Return [0]");
            System.out.println("==========================================");
            int input = InputHelper.getRangedInt("➤ Enter desired action [0 - 3]: ", 0, 3);
            if(input == 0){
                System.out.println("Returning");
                return;
            }
            switch (input){
                case 1 -> {
                    PrescriptionDAO.loadPrescriptionList();
                    PrescriptionServices.addToList(PrescriptionList.getPrescriptionList().get(index - 1));
                }
                case 2 -> {
                    PrescriptionDAO.loadPrescriptionList();
                    PrescriptionServices.modifyQuantity(PrescriptionList.getPrescriptionList().get(index - 1));
                }
                case 3 -> {
                    PrescriptionDAO.loadPrescriptionList();
                    PrescriptionServices.removeFromList(PrescriptionList.getPrescriptionList().get(index - 1));
                }
                case 0 -> {
                    System.out.println("Returning...");
                    return;
                }
            }
        }
    }


}
