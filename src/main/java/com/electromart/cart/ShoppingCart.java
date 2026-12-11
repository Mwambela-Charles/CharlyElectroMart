/**
 * This class will allow customers to add products to their cart, remove the products, Update product quantity, view cart contents, calculate total price.
 *
 *
 */

package com.electromart.cart;

import com.electromart.model.product.Product;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {

    private int cartId;
    private int customerId;
    private List<CartItem> items;

    public ShoppingCart(int cartId, int customerId) {
        this.cartId = cartId;
        this.customerId = customerId;
        this.items = new ArrayList<>();
    }

    public int getCartId() {
        return cartId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public List<CartItem> getItems() {
        return new ArrayList<>(items);
    }

    // Add a product to the cart
    public void addProduct(Product product, int quantity) {

        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }

        for (CartItem item : items) {
            if (item.getProduct().getProductId()
                    == product.getProductId()) {

                item.setQuantity(item.getQuantity() + quantity);
                System.out.println("Product quantity updated.");
                return;
            }
        }

        items.add(new CartItem(product, quantity));
        System.out.println("Product added to cart successfully.");
    }

    // Remove a product from the cart
    public void removeProduct(int productId) {

        boolean removed = items.removeIf(item ->
                item.getProduct().getProductId() == productId);

        if (removed) {
            System.out.println("Product removed from cart.");
        } else {
            System.out.println("Product not found in cart.");
        }
    }

    // Update product quantity
    public void updateQuantity(int productId, int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }

        for (CartItem item : items) {
            if (item.getProduct().getProductId() == productId) {
                item.setQuantity(quantity);
                System.out.println("Quantity updated successfully.");
                return;
            }
        }

        System.out.println("Product not found in cart.");
    }

    // Calculate cart total
    public double calculateTotal() {

        double total = 0;

        for (CartItem item : items) {
            total += item.getSubtotal();
        }

        return total;
    }

    // Display cart contents
    public void displayCart() {

        System.out.println("\n========== ELECTROMART SHOPPING CART ==========");
        System.out.println("Cart ID: " + cartId);
        System.out.println("Customer ID: " + customerId);

        if (items.isEmpty()) {
            System.out.println("Your shopping cart is empty.");
            return;
        }

        for (CartItem item : items) {
            item.displayCartItem();
            System.out.println("--------------------------------");
        }

        System.out.println("TOTAL: KES " + calculateTotal());
        System.out.println("===============================================");
    }

    // Clear the cart
    public void clearCart() {
        items.clear();
        System.out.println("Shopping cart cleared.");
    }

    // Check whether cart is empty
    public boolean isEmpty() {
        return items.isEmpty();
    }
}
