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

    /**
     * <p>
     *     This displays the UI of the doctor's dashboard.
     *     Doctor is prompted to select 0-3.
     *     Options include: to show prescriptions, to create new prescriptions,
     *     and to remove a prescription.
     * </p>
     * @throws SQLException if there is an error with the database or showing/creating/removing prescriptions
     */
    public static void dashBoard() throws SQLException {
        while(true){
            System.out.println("\n+------------------------------------+");
            System.out.println("|     🏥 Welcome to MediBuddy 🏥     |");
            System.out.println("+------------------------------------+");
            System.out.println("| 1 | Show prescriptions             |");
            System.out.println("| 2 | Create new prescription        |");
            System.out.println("| 3 | Remove a prescription          |");
            System.out.println("| 0 | Log out                        |");
            System.out.println("+------------------------------------+");

            int input = InputHelper.getRangedInt("➡️ Enter desired action [0 - 3]: ", 0, 3);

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
                        System.out.println("\n--------------------------------------");
                        System.out.println("⚠️ You do not have any prescription list ⚠️");
                        System.out.println("--------------------------------------");;
                        continue;
                    }
                    PrescriptionServices.removeList();
                }
                case 0 -> {
                    System.out.println("--------------------------------------");
                    System.out.println("🟢 Account successfully logged out");
                    return;
                }
            }

        }
    }

    private static void selectPrescription() throws SQLException {
        while(true){
            PrescriptionDAO.loadPrescriptionList();
            if(PrescriptionList.getPrescriptionList().isEmpty()){
                System.out.println("🔄 You do not have any prescription list, returning");
                return;
            }

            System.out.println("\n--------------------------------------");
            System.out.println("      📋 Prescription Codes 📋        ");
            System.out.println("--------------------------------------");
            int i = 1;
            for(Prescription prescription : PrescriptionList.getPrescriptionList()){
                System.out.printf(" ➤ | %d | Code %d \n", i, prescription.getCode());
                i++;
            }

            System.out.println(" ➤ | 0 | Return");
            System.out.println("--------------------------------------");
            int input = InputHelper.getRangedInt("➡️ Select a prescription: ", 0, PrescriptionList.getPrescriptionList().size());
            if(input == 0){
                System.out.println("--------------------------------------");
                System.out.println("🔄 Returning...");
                return;
            }
            prescriptionMenu(input);
        }

    }

    private static void prescriptionMenu(int index) throws SQLException {
        while(true){
            PrescriptionDAO.loadPrescriptionList();

            System.out.println("\n+--------------------------------------------+");
            System.out.printf("|          ℞ Prescription Code: %d ℞          |\n", PrescriptionList.getPrescriptionList().get(index - 1).getCode());
            PrescriptionServices.showProducts(PrescriptionList.getPrescriptionList().get(index - 1));

            System.out.println("+--------------------------------------------+");
            System.out.println("| 1 | Add product                            |");
            System.out.println("| 2 | Modify quantity                        |");
            System.out.println("| 3 | Remove product                         |");
            System.out.println("| 0 | Return                                 |");
            System.out.println("+--------------------------------------------+");
            int input = InputHelper.getRangedInt("➡️ Enter desired action [0 - 3]: ", 0, 3);
            if(input == 0){
                System.out.println("--------------------------------------");
                System.out.println("🔄 Returning");
                return;
            }
            switch (input){
                case 1 -> {
                    PrescriptionDAO.loadPrescriptionList();
                    PrescriptionServices.addToList(PrescriptionList.getPrescriptionList().get(index - 1));
                    return;
                }
                case 2 -> {
                    PrescriptionDAO.loadPrescriptionList();
                    PrescriptionServices.modifyQuantity(PrescriptionList.getPrescriptionList().get(index - 1));
                    return;
                }
                case 3 -> {
                    PrescriptionDAO.loadPrescriptionList();
                    PrescriptionServices.removeFromList(PrescriptionList.getPrescriptionList().get(index - 1));
                    return;
                }
                case 0 -> {
                    System.out.println("🔄 Returning...");
                    return;
                }
            }
        }
    }


}
