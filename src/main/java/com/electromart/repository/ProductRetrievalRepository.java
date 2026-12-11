
package com.electromart.repository;

import com.electromart.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ProductRetrievalRepository {

    public List<Map<String, Object>> getAllProducts()
            throws SQLException {

        List<Map<String, Object>> products = new ArrayList<>();

        String sql = "SELECT product_id, product_name, description, " +
                "category, price, stock_quantity, product_type " +
                "FROM products WHERE is_active = TRUE";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                Map<String, Object> product = new LinkedHashMap<>();

                product.put("productId",
                        result.getInt("product_id"));

                product.put("productName",
                        result.getString("product_name"));

                product.put("description",
                        result.getString("description"));

                product.put("category",
                        result.getString("category"));

                product.put("price",
                        result.getBigDecimal("price"));

                product.put("stockQuantity",
                        result.getInt("stock_quantity"));

                product.put("productType",
                        result.getString("product_type"));

                products.add(product);
            }
        }

        return products;
    }

    public void displayAllProducts() throws SQLException {

        List<Map<String, Object>> products = getAllProducts();

        if (products.isEmpty()) {
            System.out.println("No products are currently available.");
            return;
        }

        System.out.println("\n========== ELECTROMART PRODUCTS ==========");

        for (Map<String, Object> product : products) {

            System.out.println("------------------------------------------");
            System.out.println("Product ID: " + product.get("productId"));
            System.out.println("Name: " + product.get("productName"));
            System.out.println("Description: " + product.get("description"));
            System.out.println("Category: " + product.get("category"));
            System.out.println("Price: KES " + product.get("price"));
            System.out.println("Stock: " + product.get("stockQuantity"));
            System.out.println("Type: " + product.get("productType"));
        }

        System.out.println("------------------------------------------");
    }
}
