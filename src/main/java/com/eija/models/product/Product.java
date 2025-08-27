package com.eija.models.product;

import com.eija.enums.ProductCategory;
import com.eija.enums.ProductType;

/**
 * Represents a product in the system.
 * <p>
 * Contains details such as product ID, name, description, type, category,
 * price, and available stock.
 * </p>
 */
public class Product {

    private int productId;
    private String productName;
    private String description;
    private ProductCategory category;
    private ProductType productType;
    private float price;
    private int stocks;

    /**
     * <p>
     *     Constructor for the product class.
     * </p>
     * @param productId identifier for the product
     * @param productName name of the product
     * @param description description of the product
     * @param productType type of the product
     * @param category category of the product
     * @param price price of the product
     * @param stocks stocks of the product
     */
    public Product(int productId, String productName, String description, ProductType productType, ProductCategory category, float price, int stocks){
        this.productId = productId;
        this.productName = productName;
        this.description = description;
        this.productType = productType;
        this.category = category;
        this.price = price;
        this.stocks = stocks;
    }
    /**
     * <p>
     *     Return the identifier for the product
     * </p>
     * @return product ID
     */
    public int getId(){
        return productId;
    }

    /**
     * <p>
     *     Return the name of the product
     * </p>
     * @return productName
     */
    public String getName(){
        return productName;
    }

    /**
     * <p>
     *     Return the description of the product
     * </p>
     * @return description
     */
    public String getDescription(){
        return description;
    }

    /**
     * <p>
     *     Return the category of the product
     * </p>
     * @return category
     */
    public ProductCategory getCategory(){
        return category;
    }

    /**
     * <p>
     *     Return the type of the product.
     * </p>
     * @return productType
     */
    public ProductType getType(){
        return productType;
    }

    /**
     * <p>
     *     Return the price of the product.
     * </p>
     * @return price
     */
    public float getPrice(){
        return price;
    }

    /**
     * <p>
     *     Return the stocks of the product.
     * </p>
     * @return stocks
     */
    public int getStocks(){
        return stocks;
    }

}
