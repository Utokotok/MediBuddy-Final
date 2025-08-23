package com.eija.dao;

import com.eija.models.account.DoctorAccount;
import com.eija.models.cart.CartItem;
import com.eija.models.product.ProductCatalog;
import com.eija.redeemcode.PrescriptionList;
import com.eija.utilities.DatabaseConnection;
import com.eija.utilities.DatabaseError;

import java.sql.*;

public class RedeemCodeDAO {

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

    public static void encodeProduct(int code, CartItem item) throws SQLException {
        Connection connection = DatabaseConnection.getConnection();
        try{
            String query = "insert into redeem_code values (?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, DoctorAccount.getId());
            statement.setInt(2, code);
            statement.setInt(3, item.getProduct().getId());
            statement.setInt(4, item.getQuantity());
            statement.executeUpdate();
        }catch (SQLException e){
            DatabaseError.showError("Error in encoding products in redeem code", e.getErrorCode());
        }finally {
            connection.close();
        }
    }

    public static void updateQuantity(){
        Connection connection = DatabaseConnection.getConnection();
        try{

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
        }catch (SQLException e){
            DatabaseError.showError("Error in removing product", e.getErrorCode());
        }finally {
            connection.close();
        }
    }

    public static void loadPrescriptionList() throws SQLException {
        Connection connection = DatabaseConnection.getConnection();
        try {
            String query = "select * from redeem_code where doctor_id = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, DoctorAccount.getId());
            ResultSet resultSet = statement.executeQuery();

            PrescriptionList.clearList();
            while(resultSet.next()){
                PrescriptionList.addToList(new CartItem(ProductCatalog.getProductsList().get(resultSet.getInt("product_id")), resultSet.getInt("quantity")));
            }
        }catch (SQLException e){
            DatabaseError.showError("Error in loading prescription list", e.getErrorCode());
        }finally {
            connection.close();
        }
    }
}
