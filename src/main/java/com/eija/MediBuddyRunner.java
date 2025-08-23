package com.eija;

import com.eija.dao.ProductDAO;
import com.eija.dao.RedeemCodeDAO;
import com.eija.redeemcode.PrescriptionList;
import com.eija.ui.AuthUI;

import java.io.IOException;
import java.sql.SQLException;


public class MediBuddyRunner {
    public static void main(String args[]) throws SQLException {
//        AuthUI.loginOrSignup();
        ProductDAO.loadProducts();
        RedeemCodeDAO.loadPrescriptionList();
        PrescriptionList.showList();
    }
}