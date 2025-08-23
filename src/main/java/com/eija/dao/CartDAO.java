package com.eija.dao;

import com.eija.models.account.CustomerAccount;
import com.eija.models.cart.AccountCart;
import com.eija.models.cart.CartItem;
import com.eija.models.cart.CartServices;
import com.eija.models.product.ProductCatalog;
import com.eija.utilities.DatabaseConnection;
import com.eija.utilities.DatabaseError;

import java.sql.*;

public class CartDAO {
    /**
     * <p>
     *     Loads all the products of customer account to its cart
     * </p>
     * */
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
     * <p>
     *     Updates the quantity of a product from the customer cart database
     * </p>
     * @param productId product_id of changed quantity
     * @param quantity set to how much
     * */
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
     * <p>
     *     Handles addition of products from customer cart database
     * </p>
     * @param productId what product to add
     * */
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
     * <p>
     *     Handles removal of item from customer cart database
     * </p>
     * @param productId what item to remove
     * */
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
     * <p>
     *     Handles retrieving all items of redeem code from database
     * </p>
     * @param code redeem code
     * @return true if redeem code exists, false if not
     * */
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
