package com.eija.models.product;

import com.eija.dao.ProductDAO;
import com.eija.enums.ProductCategory;
import com.eija.enums.ProductType;
import com.eija.ui.ShopUI;

import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Provides services and utilities for displaying and filtering products.
 */
public class ProductServices {

    /**
     * <p>
     *     Display all the details of the product.
     * Displays the full description of a product, including ID, name,
     * type, category, price, stock, and detailed description.
     *</p>
     * @param product the product to display
     */
    public static void showFullDescription(Product product){
        System.out.println("\n+----------------------------------------+");
        System.out.println(" ➤ Name        : " + product.getName());
        System.out.println(" ➤ ID          : " + product.getId());
        System.out.printf(" ➤ Description : %s\n", product.getDescription());
        System.out.printf(" ➤ Type        : %s\n", product.getType());
        System.out.printf(" ➤ Category    : %s\n", product.getCategory());
        System.out.printf(" ➤ Price       : %.2f\n", product.getPrice());
        System.out.printf(" ➤ Stock       : %d\n", product.getStocks());
        System.out.println("------------------------------------------");
    }

    /**
     * <p>
     *     Displays the product and its short description
     * </p>
     * @param productList list of products
     * @throws SQLException if a database error occurs
     */
    public static void showShortProducts(ArrayList<Product> productList) throws SQLException {
        ProductCategory category = productList.getFirst().getCategory();
        System.out.println("\n+--------------------------------------------------------+");
        System.out.printf("         💉 Category of %s Products 💉              \n", category);
        System.out.println("+--------------------------------------------------------+");
        System.out.println("| ID | Product Name             | Price  | Stock         |");
        System.out.println("+--------------------------------------------------------+");

        for(Product product : productList){
            System.out.printf("| %02d | %-24s | ₱%-5s | %04d stock(s) |%n",
                    product.getId(),
                    product.getName(),
                    String.format("%05.2f", product.getPrice()),
                    product.getStocks());
        }
    }

    /**
     * <p>
     *     Filter the products by its product type.
     * </p>
     * @param type product type to filter by
     * @return list of all filtered products by its type
     * Filters all products in the catalog by the given type.
     */
    public static ArrayList<Product> filterType(ProductType type){
        ArrayList<Product> filteredProducts = new ArrayList<>();
        for(Product product : ProductCatalog.getProductsList()){
            if(product.getType() == type) filteredProducts.add(product);
        }
        return filteredProducts;
    }

    /**
     * <p>
     *     Filter the products by its category.
     *     If no product match, null is returned.
     * </p>
     * @param productList list of product to filter
     * @param category product category to filter by
     * @return all filtered products || return null if no match is found
     */
    public static ArrayList<Product> filterCategory(ArrayList<Product> productList, ProductCategory category){
        ArrayList<Product> filteredProducts = new ArrayList<>();
        for(Product product : productList){
            if(product.getCategory() == category) filteredProducts.add(product);
        }
        if(filteredProducts.isEmpty()) return null;
        return filteredProducts;
    }
}
