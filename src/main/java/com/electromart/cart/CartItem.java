
package com.electromart.cart;

import com.electromart.model.product.Product;

public class CartItem {

    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }

        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero. How can you purchase negative items ~sana Shamba");
        }

        this.quantity = quantity;
    }

    public double getSubtotal() {
        return product.getPrice() * quantity;
    }

    public void displayCartItem() {
        System.out.println("Product: " + product.getProductName());
        System.out.println("Quantity: " + quantity);
        System.out.println("Unit Price: KES " + product.getPrice());
        System.out.println("Subtotal: KES " + getSubtotal());
    }
}
/**
 * This class stores a product and its quantity
 * calculates the item's subtotal and  also prevents invalid quantities
 *It uses a Product object, allowing phones,laptops,accessories and digital products to be stored in the same cart.
 * It also demonstrates Composition/ has-a relationship: CartItem has a Product
 *
 */