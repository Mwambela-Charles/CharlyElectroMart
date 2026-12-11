
package com.electromart.service;

import com.electromart.model.product.Product;
import com.electromart.model.product.PhysicalProduct;
import com.electromart.model.product.DigitalProduct;
import com.electromart.model.product.SubscriptionProduct;

import com.electromart.repository.ProductRepository;
import com.electromart.repository.ProductRetrievalRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class ProductService {

    //encapsulation - by declaring the attributes as private

    private final ProductRepository productRepository;
    private final ProductRetrievalRepository productRetrievalRepository;

    public ProductService() {
        this.productRepository = new ProductRepository();
        this.productRetrievalRepository =
                new ProductRetrievalRepository();
    }

    public int addProduct(Product product, String category,
                          int stockQuantity, String productType)
            throws SQLException {

        // Check product object
        if (product == null) {
            throw new IllegalArgumentException(
                    "Product cannot be null."
            );
        }

        // Validate product name
        if (product.getProductName() == null ||
                product.getProductName().isBlank()) {

            throw new IllegalArgumentException(
                    "Product name is required."
            );
        }

        // Validate product price
        if (!Double.isFinite(product.getPrice()) ||
                product.getPrice() <= 0) {

            throw new IllegalArgumentException(
                    "Product price must be greater than zero."
            );
        }

        // Validate category
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException(
                    "Product category is required."
            );
        }

        // Validate stock
        if (stockQuantity < 0) {
            throw new IllegalArgumentException(
                    "Stock quantity cannot be negative."
            );
        }

        // Validate product type
        if (productType == null || productType.isBlank()) {
            throw new IllegalArgumentException(
                    "Product type is required."
            );
        }

        String type = productType.trim().toUpperCase();

        if (!type.equals("PHYSICAL") &&
                !type.equals("DIGITAL") &&
                !type.equals("SUBSCRIPTION")) {

            throw new IllegalArgumentException(
                    "Invalid product type."
            );
        }

        // Ensure product type matches its Java class
        if (type.equals("PHYSICAL") &&
                !(product instanceof PhysicalProduct)) {

            throw new IllegalArgumentException(
                    "Physical products must extend PhysicalProduct."
            );
        }

        if (type.equals("DIGITAL") &&
                !(product instanceof DigitalProduct)) {

            throw new IllegalArgumentException(
                    "Digital products must be DigitalProduct objects."
            );
        }

        if (type.equals("SUBSCRIPTION") &&
                !(product instanceof SubscriptionProduct)) {

            throw new IllegalArgumentException(
                    "Subscription products must be SubscriptionProduct objects."
            );
        }

        // Non-physical products do not require physical stock
        if (!type.equals("PHYSICAL") && stockQuantity != 0) {
            throw new IllegalArgumentException(
                    "Digital and subscription products must have zero physical stock."
            );
        }

        return productRepository.addProduct(
                product,
                category.trim(),
                stockQuantity,
                type
        );
    }

    public List<Map<String, Object>> getAllProducts()
            throws SQLException {

        return productRetrievalRepository.getAllProducts();
    }

    public void displayAllProducts() throws SQLException {

        productRetrievalRepository.displayAllProducts();
    }
}
