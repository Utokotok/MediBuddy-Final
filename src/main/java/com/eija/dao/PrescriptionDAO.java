package com.eija.dao;

import com.eija.models.account.DoctorAccount;
import com.eija.models.cart.CartItem;
import com.eija.models.product.ProductCatalog;
import com.eija.redeemcode.Prescription;
import com.eija.redeemcode.PrescriptionList;
import com.eija.utilities.DatabaseConnection;
import com.eija.utilities.DatabaseError;

import java.sql.*;
import java.util.ArrayList;

public class PrescriptionDAO {
    public static int generateCode() throws SQLException {
        Connection connection = DatabaseConnection.getConnection();
        int code = 0;
        try{
            String query = "select max(code) from redeem_code";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            if(resultSet.next()){
                code = resultSet.getInt("max(code)");
            }
        }catch (SQLException e){
            DatabaseError.showError("Error in encoding products in redeem code", e.getErrorCode());
        }finally {
            connection.close();
        }
        return code + 1;
    }

    public static boolean encodeProduct(int code, CartItem item) throws SQLException {
        Connection connection = DatabaseConnection.getConnection();
        try{
            String query = "insert into redeem_code values (?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, DoctorAccount.getId());
            statement.setInt(2, code);
            statement.setInt(3, item.getProduct().getId());
            statement.setInt(4, item.getQuantity());
            statement.executeUpdate();
        }catch (SQLIntegrityConstraintViolationException e){
            return false;
        } catch (SQLException e){
            DatabaseError.showError("Error in encoding products in redeem code", e.getErrorCode());
        }finally {
            connection.close();
        }
        System.out.println("Product successfully added to prescription");
        return true;
    }

    public static void updateQuantity(int quantity, int code, CartItem item) throws SQLException {
        Connection connection = DatabaseConnection.getConnection();
        try{
            String query = "update redeem_code set quantity = ? where doctor_id = ? and code = ? and product_id = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, quantity);
            statement.setInt(2, DoctorAccount.getId());
            statement.setInt(3, code);
            statement.setInt(4, item.getProduct().getId());
            statement.executeUpdate();
        }catch (SQLException e){
            DatabaseError.showError("Error in updating quantity", e.getErrorCode());
        }finally {
            connection.close();
        }
    }

    public static void removeProduct(int code, CartItem item) throws SQLException {
        Connection connection = DatabaseConnection.getConnection();
        try{
            String query = "delete from redeem_code where doctor_id = ? and product_id = ? and code = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, DoctorAccount.getId());
            statement.setInt(2, item.getProduct().getId());
            statement.setInt(3, code);
            statement.executeUpdate();
        }catch (SQLException e){
            DatabaseError.showError("Error in removing product", e.getErrorCode());
        }finally {
            connection.close();
        }
    }

    public static void removePrescription(int code) throws SQLException {
        Connection connection = DatabaseConnection.getConnection();
        try{
            String query = "delete from redeem_code where doctor_id = ? and code = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, DoctorAccount.getId());
            statement.setInt(2, code);
            statement.executeUpdate();
        }catch (SQLException e){
            DatabaseError.showError("Error in removing prescription", e.getErrorCode());
        }finally {
            connection.close();
        }
    }

    public static void loadPrescriptionList() throws SQLException {
        PrescriptionList.clearList();
        Connection connection = DatabaseConnection.getConnection();
        try {
            for(int code : getCodeList()){
                ArrayList<CartItem> cartList = new ArrayList<>();
                String query = "select * from redeem_code where doctor_id = ? and code = ?";
                PreparedStatement statement = connection.prepareStatement(query);
                statement.setInt(1, DoctorAccount.getId());
                statement.setInt(2, code);
                ResultSet resultSet = statement.executeQuery();
                while (resultSet.next()){
                    cartList.add(new CartItem(ProductCatalog.getProductsList().get(resultSet.getInt("product_id") - 1), resultSet.getInt("quantity")));
                }
                PrescriptionList.addToList(new Prescription(cartList, code));
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
            DatabaseError.showError("Error in loading prescription list", e.getErrorCode());
        }finally {
            connection.close();
        }
    }

    private static ArrayList<Integer> getCodeList() throws SQLException {
        ArrayList<Integer> codeList = new ArrayList<>();
        Connection connection = DatabaseConnection.getConnection();
        try{
            String query = "select distinct code from redeem_code where doctor_id = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, DoctorAccount.getId());
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()){
                codeList.add(resultSet.getInt("code"));
            }
        }catch (SQLException e){
            DatabaseError.showError("Error in getting redeem code list", e.getErrorCode());
        }finally {
            connection.close();
        }
        return codeList;
    }
}
