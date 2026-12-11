
package com.electromart.model.product;

public class ComputerAccessory extends PhysicalProduct {

    private String brand;
    private String accessoryType;

    public ComputerAccessory(int productId, String productName,
                             String description, double price,
                             int stockQuantity, double weight,
                             String brand, String accessoryType) {

        super(productId, productName, description,
                price, stockQuantity, weight);

        this.brand = brand;
        this.accessoryType = accessoryType;
    }

    public String getBrand() {
        return brand;
    }

    public String getAccessoryType() {
        return accessoryType;
    }

    @Override
    public void displayDetails() {
        System.out.println("Computer Accessory: " + getProductName());
        System.out.println("Brand: " + brand);
        System.out.println("Type: " + accessoryType);
        System.out.println("Price: KES " + getPrice());
        System.out.println("Available Stock: " + getStockQuantity());
    }
}
/**
 * Inherits common product information from PhysicalProduct
 * Stores the accessory brand and type
 * Overrides displayDetails() to show accessory-specific information
 */