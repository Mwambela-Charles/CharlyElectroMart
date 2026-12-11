
package com.electromart.model.product;

public class ElectronicComponent extends PhysicalProduct {

    private String componentType;
    private String specifications;

    public ElectronicComponent(int productId, String productName,
                               String description, double price,
                               int stockQuantity, double weight,
                               String componentType,
                               String specifications) {

        super(productId, productName, description,
                price, stockQuantity, weight);

        this.componentType = componentType;
        this.specifications = specifications;
    }

    public String getComponentType() {
        return componentType;
    }

    public String getSpecifications() {
        return specifications;
    }

    @Override
    public void displayDetails() {
        System.out.println("Electronic Component: " + getProductName());
        System.out.println("Component Type: " + componentType);
        System.out.println("Specifications: " + specifications);
        System.out.println("Price: KES " + getPrice());
        System.out.println("Available Stock: " + getStockQuantity());
    }
}
