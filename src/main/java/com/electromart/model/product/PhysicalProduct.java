/*
*this is also an abstract class where other physical products classes would implement displayDetails();
 */

package com.electromart.model.product;

public abstract class PhysicalProduct extends Product {

    private int stockQuantity;
    private double weight;

    public PhysicalProduct(int productId, String productName,
                           String description, double price,
                           int stockQuantity, double weight) {

        super(productId, productName, description, price);

        this.stockQuantity = stockQuantity;
        this.weight = weight;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public double getWeight() {
        return weight;
    }

    public void setStockQuantity(int stockQuantity) {
        if (stockQuantity < 0) {
            throw new IllegalArgumentException(
                    "Stock cannot be negative."
            );
        }

        this.stockQuantity = stockQuantity;
    }

    public void reduceStock(int quantity) {
        if (quantity <= 0 || quantity > stockQuantity) {
            throw new IllegalArgumentException(
                    "The ordered stock exceeds the available stock please reconsider"
            );
        }

        stockQuantity -= quantity;
    }
}
