package com.eija.dao;

import com.eija.models.account.CustomerAccount;
import com.eija.models.cart.AccountCart;
import com.eija.models.cart.CartItem;
import com.eija.models.cart.CartServices;
import com.eija.models.product.ProductCatalog;
import com.eija.utilities.DatabaseConnection;
import com.eija.utilities.DatabaseError;

import java.sql.*;

/**
 * Data Access Object (DAO) class that manages customer cart operations.
 * <p>
 * Provides methods to load, update, add, and remove cart items, as well as
 * verify redeem codes. All operations interact directly with the database.
 * </p>
 */
public class CartDAO {
    /**
     * Loads all the products of the current customer account into its cart.
     * <p>
     * Fetches items from the {@code customer_cart} table and populates the
     * in-memory cart with their details, updating each item's total price
     * and recalculating the cart total.
     * </p>
     *
     * @throws SQLException if a database access error occurs
     */
    public static void loadCustomerCart() throws SQLException {
        AccountCart.getCart().clear();
        Connection SQLConnection = DatabaseConnection.getConnection();
        String SQLStatement = "select * from customer_cart where user_id = ?";
        try {
            PreparedStatement statement = SQLConnection.prepareStatement(SQLStatement);
            statement.setInt(1, CustomerAccount.getId());
            ResultSet result = statement.executeQuery();

            while(result.next()){
                int productId = result.getInt("product_id");
                int quantity = result.getInt("quantity");
                AccountCart.addToCart(new CartItem(ProductCatalog.getProductsList().get(productId - 1), quantity));
            }
        }catch (SQLException e){
            DatabaseError.showError("Error fetching customer cart", e.getErrorCode());
        }finally {
            SQLConnection.close();
        }

        //update each cart item price
        for(CartItem item : AccountCart.getCart()){
            item.updateTotalPrice();
        }

        //update total cart price
        AccountCart.updateTotalPrice();
    }


    /**
     * Updates the quantity of a product in the {@code customer_cart} table.
     *
     * @param productId the ID of the product whose quantity is updated
     * @param quantity  the new quantity to set
     * @throws SQLException if a database access error occurs
     */
    public static void updateQuantity(int productId, int quantity) throws SQLException {
        Connection connection = DatabaseConnection.getConnection();
        try{
            String query = "update customer_cart set quantity = ? where user_id = ? and product_id = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, quantity);
            statement.setInt(2, CustomerAccount.getId());
            statement.setInt(3, productId);
            statement.executeUpdate();
        }catch (SQLException e){
            DatabaseError.showError("Error updating product quantity", e.getErrorCode());
        }finally {
            connection.close();
        }
    }

    /**
     * Adds a product to the {@code customer_cart} table.
     *
     * @param productId the ID of the product to add
     * @return true if the product was successfully added,
     *         false if the product already exists or a database error occurred
     * @throws SQLException if a database access error occurs
     */
    public static boolean addToCart(int productId) throws SQLException {
        Connection connection = DatabaseConnection.getConnection();
        try{
            String query = "insert into customer_cart values (?, ?, 1)";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, CustomerAccount.getId());
            statement.setInt(2, productId);
            statement.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e){
            return false;
        }catch (SQLException e) {
            DatabaseError.showError("Error adding product to cart", e.getErrorCode());
            return false;
        }finally {
            connection.close();
        }
        return true;
    }

    /**
     * Removes a product from the {@code customer_cart} table.
     *
     * @param productId the ID of the product to remove
     * @throws SQLException if a database access error occurs
     */
    public static void removeToCart(int productId) throws SQLException {
        Connection connection = DatabaseConnection.getConnection();
        try{
            String query = "delete from customer_cart where user_id = ? and product_id = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, CustomerAccount.getId());
            statement.setInt(2, productId);
            statement.executeUpdate();
        }catch (SQLException e){
            DatabaseError.showError("Error removing product from cart", e.getErrorCode());
        }finally {
            connection.close();
        }
    }

    /**
     * Verifies whether a redeem code exists in the {@code redeem_code} table.
     * <p>
     * If the code is valid, it is applied to the cart using
     * {@link CartServices#encodeRedeemCode(ResultSet)}.
     * </p>
     *
     * @param code the redeem code to verify
     * @return true if the redeem code exists and was applied, false otherwise
     * @throws SQLException if a database access error occurs
     */
    public static boolean verifyRedeemCode(int code) throws SQLException {
        ResultSet result = null;
        Connection connection = DatabaseConnection.getConnection();
        try{
            String query = "select * from redeem_code where code = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, code);
            result = statement.executeQuery();
            if(result.next()){
                CartServices.encodeRedeemCode(result);
            } else{
                return false;
            }
        }catch (SQLException e){
            DatabaseError.showError("Error verifying redeem code", e.getErrorCode());
        }finally {
            connection.close();
        }
        return true;
    }
}
