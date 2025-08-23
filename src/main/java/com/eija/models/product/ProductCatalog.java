package com.eija.models.product;

import java.util.ArrayList;

public class ProductCatalog {
    private static ArrayList<Product> productsList = new ArrayList<>();

    public static ArrayList<Product> getProductsList(){
        return productsList;
    }

    public static void clearList(){
        productsList.clear();
    }

    public static void addProduct(Product product){
        productsList.add(product);
    }


}
