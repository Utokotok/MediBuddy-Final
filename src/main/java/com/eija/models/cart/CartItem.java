package com.eija.models.cart;

import com.eija.dao.CartDAO;
import com.eija.models.product.Product;

import java.sql.SQLException;

public class CartItem {
    private Product product;
    private int quantity;
    private float totalPrice;

    public CartItem(Product product, int quantity){
        this.product = product;
        this.quantity = quantity;
        updateTotalPrice();
    }

    public void updateTotalPrice(){
        totalPrice = product.getPrice() * quantity;
    }

    public Product getProduct(){
        return product;
    }

    public int getQuantity(){
        return quantity;
    }

    public float getTotalPrice(){
        return totalPrice;
    }

    void modifyQuantity(int inputQuantity) throws SQLException {
        if(inputQuantity > product.getStocks()){
            System.out.println("------------------------------------------");
            System.out.println("⚠️ Product does not have enough stocksa ⚠️");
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
