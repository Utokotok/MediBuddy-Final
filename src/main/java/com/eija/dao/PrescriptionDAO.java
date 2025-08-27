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

/**
 * Data Access Object (DAO) for handling prescription operations.
 * <p>
 * This class provides methods to generate prescription codes, encode products,
 * update quantities, remove products, and load prescriptions from the database.
 * </p>
 */
public class PrescriptionDAO {
    /**
     * <p>
     *    This generates a redeem code by selecting the highest existing code value in the
     *    SQL database and incrementing it.
     *
     *    In SQL, it searches the 'redeem_code' table to find the maximum existing value in the column 'code'.
     *</p>
     * @return the maximum value + 1 as the redeemable code
     * @throws SQLException if there is an error in the query or connection with the database.
     */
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
            DatabaseError.showError("⚠️ Error in encoding products in redeem code ⚠️", e.getErrorCode());
        }finally {
            connection.close();
        }
        return code + 1;
    }

    /**
     * <p>
     *     This encodes a product into the SQL to the table 'redeem_code' as part of a prescription.
     *</p>
     * @param code this identifies which redeem_code a product will be under
     * @param item this is the product that contains the product ID and quantity
     * @return true if the product is successfully added as a prescription ||
     * @return false if there is a constraint violation or an SQL error
     * @throws SQLException if there is an error in the encoding of products or connection with the database
     */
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
            DatabaseError.showError("⚠️ Error in encoding products in redeem code ⚠️", e.getErrorCode());
            return false;
        }finally {
            connection.close();
        }
        return true;
    }

    /**
     * <p>
     *    This updates the quantity of a product in the SQL 'redeem_code' table.
     *
     *    This modifies the quantity value of a product in the prescription code using the
     *    product's redeem code, Doctor's ID, and its Product ID provided.
     *</p>
     * @param quantity the new quantity of the product
     * @param code the redeem code which the product is under
     * @param item the cart item that contains the product ID
     * @throws SQLException if there is an error in the updating of quantity or connection with the database
     */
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

    /**
     * <p>
     *    This removes a product in the SQL 'redeem_code' table.
     *
     *    This deletes a product in the prescription code using the product's redeem code, Doctor's ID, and
     *    its Product ID provided.
     *</p>
     * @param code the redeem code which the product is under
     * @param item the cart item that contains the product ID
     * @throws SQLException if there is an error in the removing of product or connection with the database
     */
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

    /**
     * <p>
     *    This removes the whole prescription in the SQL 'redeem_code' table.
     *
     *    This deletes a prescription using the Doctor's ID and the prescription code.
     * </p>
     * @param code the redeem code that contains the prescripted medicines.
     * @throws SQLException if there is an error in the removing of prescription or connection with the database
     */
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

    /**
     * <p>
     *    This loads up the prescription list, the current logged-in doctor has created.
     *
     *    The method retrieves all the prescription that is connected with the Doctor's ID.
     * </p>
     * @throws SQLException if there is an error in the loading of prescriptions or connection with the database
     */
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

    /**
     * <p>
     *    This loads up all the prescription codes created by the current logged-in doctor.
     *
     *    In SQL, this queries all the codes linked to the Doctor ID.
     *</p>
     * @return the list of prescription codes created by the doctor
     * @throws SQLException if there is an error in the loading the list prescription codes or
     * connection with the database
     */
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
