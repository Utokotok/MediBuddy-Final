package com.eija.dao;

import java.sql.*;

import com.eija.models.product.Product;
import com.eija.models.product.ProductCatalog;
import com.eija.enums.ProductType;
import com.eija.enums.ProductCategory;
import com.eija.utilities.DatabaseConnection;
import com.eija.utilities.DatabaseError;

public class ProductDAO {
    /**
     * <p>
     *     Loads all product to the ProductCatalog productList arraylist
     * </p>
     * */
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
