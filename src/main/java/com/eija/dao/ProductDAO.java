package com.eija.dao;

import java.sql.*;

import com.eija.models.product.Product;
import com.eija.models.product.ProductCatalog;
import com.eija.enums.ProductType;
import com.eija.enums.ProductCategory;
import com.eija.utilities.DatabaseConnection;
import com.eija.utilities.DatabaseError;

/**
 * <p>
 * Data Access Object (DAO) class responsible for interacting with the product
 * </p>
 */
public class ProductDAO {
    /**
     * Loads all products from the <code>product</code> table into
     * the {@link ProductCatalog}'s product list.
     * <p>
     * Each product record retrieved from the database is mapped into
     * a {@link Product} object and stored inside {@link ProductCatalog}.
     * </p>
     *
     * @throws SQLException if a database access error occurs
     */
    public static void loadProducts() throws SQLException {
        ProductCatalog.clearList();
        Connection connection = DatabaseConnection.getConnection();
        ResultSet result = null;
        try {
            String query = "select * from product;";
            Statement statement = connection.createStatement();
            result = statement.executeQuery(query);
        }catch (SQLException e){
            DatabaseError.showError("Error loading products", e.getErrorCode());
            return;
        }

        while(result.next()){
            ProductType type = ProductType.getType(result.getInt("product_type"));
            ProductCatalog.addProduct(new Product(
                    result.getInt("product_id"),
                    result.getString("product_name"),
                    result.getString("product_description"),
                    type,
                    ProductCategory.valueOf((result.getString("product_category")).toUpperCase()),
                    result.getFloat("product_price"),
                    result.getInt("product_stock"))
            );
        }
        connection.close();
    }

    /**
     * <p>
     * Reduces a specific product's quantity in the SQL database.
     *
     * Updates the product's quantity in the database by subtracting the specified quantity to
     * the current stock value of the product.
     * </p>
     * @param productId contains the ID of the product
     * @param quantity contains the quantity to subtract to the current stock of the product
     * @param stocks contains the current stock of the product
     * @throws SQLException if there is an error in the update or connection with the database
     */
    public static void reduceStocks(int productId, int quantity, int stocks) throws SQLException {
        Connection SQLConnection = DatabaseConnection.getConnection();
        try{
            String SQLStatement = "update product set product_stock = ? where product_id = ?";
            PreparedStatement statement = SQLConnection.prepareStatement(SQLStatement);
            statement.setInt(1, stocks - quantity);
            statement.setInt(2, productId);
            statement.executeUpdate();
        }catch (SQLException e){
            DatabaseError.showError("Error in stocks", e.getErrorCode());
            return;
        }finally {
            SQLConnection.close();
        }
    }
}
