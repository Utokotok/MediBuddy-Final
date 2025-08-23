package com.eija.models.product;

import com.eija.enums.ProductCategory;
import com.eija.enums.ProductType;

import java.util.ArrayList;

public class ProductServices {

    public static void showFullDescription(Product product){
        System.out.println("==========================================");
        System.out.println("Name: " + product.getName());
        System.out.println("ID: " + product.getId());
        System.out.printf("Description: %s\n", product.getDescription());
        System.out.printf("Type: %s\n", product.getType());
        System.out.printf("Category: %s\n", product.getCategory());
        System.out.printf("Price: %.2f\n", product.getPrice());
        System.out.printf("Stock: %d\n", product.getStocks());
    }

    public static void showShortDescription(Product product){
        System.out.printf("[%d] %s [%d]\n", product.getId(), product.getName(), product.getId());
    }

    public static void showFullProducts(ArrayList<Product> productList){
        for(Product product : productList){
            showFullDescription(product);
        }
    }

    public static void showShortProducts(ArrayList<Product> productList){
        for(Product product : productList){
            showShortDescription(product);
        }
    }

    public static ArrayList<Product> filterType(ProductType type){
        ArrayList<Product> filteredProducts = new ArrayList<>();
        for(Product product : ProductCatalog.getProductsList()){
            if(product.getType() == type) filteredProducts.add(product);
        }
        return filteredProducts;
    }

    public static ArrayList<Product> filterCategory(ArrayList<Product> productList, ProductCategory category){
        ArrayList<Product> filteredProducts = new ArrayList<>();
        for(Product product : productList){
            if(product.getCategory() == category) filteredProducts.add(product);
        }
        if(filteredProducts.isEmpty()) return null;
        return filteredProducts;
    }
}
