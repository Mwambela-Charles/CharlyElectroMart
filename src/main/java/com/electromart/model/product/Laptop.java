
package com.electromart.model.product;

public class Laptop extends PhysicalProduct {

    private String brand;
    private String processor;
    private String ram;
    private String storageCapacity;

    public Laptop(int productId, String productName,
                  String description, double price,
                  int stockQuantity, double weight,
                  String brand, String processor,
                  String ram, String storageCapacity) {

        super(productId, productName, description,
                price, stockQuantity, weight);

        this.brand = brand;
        this.processor = processor;
        this.ram = ram;
        this.storageCapacity = storageCapacity;
    }

    public String getBrand() {
        return brand;
    }

    public String getProcessor() {
        return processor;
    }

    public String getRam() {
        return ram;
    }

    public String getStorageCapacity() {
        return storageCapacity;
    }

    @Override
    public void displayDetails() {
        System.out.println("Laptop: " + getProductName());
        System.out.println("Brand: " + brand);
        System.out.println("Processor: " + processor);
        System.out.println("RAM: " + ram);
        System.out.println("Storage: " + storageCapacity);
        System.out.println("Price: KES " + getPrice());
        System.out.println("Available Stock: " + getStockQuantity());
    }
}
