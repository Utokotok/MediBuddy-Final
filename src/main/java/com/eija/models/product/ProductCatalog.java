package com.eija.models.product;

import java.util.ArrayList;
/**
 * Maintains a catalog of all products in the system.
 * <p>
 * Provides methods to access, add, and clear products from the catalog.
 * </p>
 */
public class ProductCatalog {
    /**
     * <p>
     *     Holds all the product in a list.
     * </p>
     */
    private static ArrayList<Product> productsList = new ArrayList<>();

    /**
     *
     * @return list of the Product object
     */
    public static ArrayList<Product> getProductsList(){
        return productsList;
    }

    /**
     * <p>
     *     Clears all the product.
     * </p>
     */
    public static void clearList(){
        productsList.clear();
    }

    /**
     * <p>
     *     Adds a product
     * </p>
     * @param product to be added
     */
    public static void addProduct(Product product){
        productsList.add(product);
    }


}
