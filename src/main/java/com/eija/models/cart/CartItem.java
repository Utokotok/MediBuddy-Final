package com.eija.models.cart;

import com.eija.dao.CartDAO;
import com.eija.models.product.Product;

import java.sql.SQLException;
/**
 * <p>
 *     Shows the item in the cart associated with the specific product, quantity, and total price
 * </p>
 */
public class CartItem {
    private Product product;
    private int quantity;
    private float totalPrice;

    /**
     * <p>
     *     Constructor for the class.
     *     Updates the total price.
     * </p>
     * @param product the product being added to the cart
     * @param quantity the quantity of the product being added.
     */
    public CartItem(Product product, int quantity){
        this.product = product;
        this.quantity = quantity;
        updateTotalPrice();
    }

    /**
     * <p>
     *     Updates the total price of the product based on the price and quantity
     * </p>
     */
    public void updateTotalPrice(){
        totalPrice = product.getPrice() * quantity;
    }

    /**
     * Returns the product of the cart item
     * @return product object
     */
    public Product getProduct(){
        return product;
    }

    /**
     * Returns the total quantity for the cart item
     * @return quantity as int
     */
    public int getQuantity(){
        return quantity;
    }

    /**
     * Returns the total price for the cart item
     * @return totalPrice as float
     */
    public float getTotalPrice(){
        return totalPrice;
    }

    /**
     * <p>
     *     Modifies the quantity of the item in the cart.
     *     If the input value is more than the remaining stocks, it adjusts to add
     *     the rest of the stocks available and computes for the total price.
     * </p>
     * @param inputQuantity new quantity to be added
     * @throws SQLException if there is an error with update
     */
    void modifyQuantity(int productId, int inputQuantity) throws SQLException {
        if(inputQuantity > product.getStocks()){
            System.out.printf("⚠️ Product ID: %02d does not have enough stocks ⚠️\n", productId);
            System.out.printf("  adding remaining stocks (%d) instead\n", this.product.getStocks());
            System.out.println("------------------------------------------");
            inputQuantity = this.getProduct().getStocks();
        }
        quantity = inputQuantity;
        CartDAO.updateQuantity(product.getId(), quantity);
        updateTotalPrice();
    }

    /**
     * <p>
     *     For doctors
     * </p>
     * */
    public void changeQuantity(int quantity){
        this.quantity = quantity;
    }

}
