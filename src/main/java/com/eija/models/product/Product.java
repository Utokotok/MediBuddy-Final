package com.eija.models.product;

import com.eija.enums.ProductCategory;
import com.eija.enums.ProductType;

public class Product {
    private int productId;
    private String productName;
    private String description;
    private ProductCategory category;
    private ProductType productType;
    private float price;
    private int stocks;

    public Product(int productId, String productName, String description, ProductType productType, ProductCategory category, float price, int stocks){
        this.productId = productId;
        this.productName = productName;
        this.description = description;
        this.productType = productType;
        this.category = category;
        this.price = price;
        this.stocks = stocks;
    }

    public int getId(){
        return productId;
    }

    public String getName(){
        return productName;
    }

    public String getDescription(){
        return description;
    }

    public ProductCategory getCategory(){
        return category;
    }

    public ProductType getType(){
        return productType;
    }

    public float getPrice(){
        return price;
    }

    public int getStocks(){
        return stocks;
    }
}
