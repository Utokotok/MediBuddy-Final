package com.eija.models.cart;

import java.util.ArrayList;

/**
 * The {@code AccountCart} class represents a shopping cart associated with an account.
 * <p>
 * It manages cart items, calculates the total price, and provides utility methods
 * to add, remove, and retrieve items in the cart.
 * </p>
 */
public class AccountCart {
    /**
     * <p>
     *     stores current user's cart item
     * </p>
     */
    private static ArrayList<CartItem> accountCart = new ArrayList<>();
    /**
     * <p>
     *     Total price of all the items in the cart
     * </p>
     */
    private static float totalPrice = 0;

    /**
     * <p>
     *     Retrieves list of items inside the cart
     * </p>
     * @return list of objects in the cart
     */
    public static ArrayList<CartItem> getCart(){
        return accountCart;
    }

    /**
     * <p>
     *     Adds a new item to the cart and updates the total price.
     * </p>
     * @param item to be added
     */
    public static void addToCart(CartItem item){
        accountCart.add(item);
        updateTotalPrice();
    }

    /**
     * <p>
     *     Recalculates the total price of all the current items in the cart
     * </p>
     */
    public static void updateTotalPrice(){
        totalPrice = 0;
        for(CartItem item : accountCart){
            totalPrice += item.getTotalPrice();
        }
    }
    /**
     * <p>
     *     Removes an item to the cart by its index and updates the total price.
     * </p>
     * @param cartIndex index of the item to be removed
     */
    public static void removeToCart(int cartIndex){
        accountCart.remove(cartIndex);
        updateTotalPrice();
    }
    /**
     * <p>
     *     Returns the current value of total price.
     * </p>
     * @return total price as float
     */
    public static float getTotalPrice(){
        return totalPrice;
    }
}
