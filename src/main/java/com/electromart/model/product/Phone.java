
package com.electromart.model.product;

public class Phone extends PhysicalProduct {

    private String brand;
    private String model;
    private String storageCapacity;

    public Phone(int productId, String productName,
                 String description, double price,
                 int stockQuantity, double weight,
                 String brand, String model,
                 String storageCapacity) {

        super(productId, productName, description,
                price, stockQuantity, weight);

        this.brand = brand;
        this.model = model;
        this.storageCapacity = storageCapacity;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getStorageCapacity() {
        return storageCapacity;
    }

    @Override
    public void displayDetails() {
        System.out.println("Phone: " + getProductName());
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Storage: " + storageCapacity);
        System.out.println("Price: KES " + getPrice());
        System.out.println("Available Stock: " + getStockQuantity());
    }
}
