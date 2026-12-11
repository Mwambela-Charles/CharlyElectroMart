
package com.electromart.model.product;

public abstract class Product {

    private int productId;
    private String productName;
    private String description;
    private double price;

    public Product(int productId, String productName,
                   String description, double price) {

        this.productId = productId;
        this.productName = productName;
        this.description = description;
        this.price = price;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException(
                    "Price cannot be negative."
            );
        }

        this.price = price;
    }

    public abstract void displayDetails();
}
