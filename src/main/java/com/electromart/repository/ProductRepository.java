
package com.electromart.repository;

import com.electromart.database.DatabaseConnection;
import com.electromart.model.product.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.SQLException;

public class ProductRepository {

    public int addProduct(Product product, String category,
                          int stockQuantity, String productType)
            throws SQLException {

        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }

        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Category is required.");
        }

        if (stockQuantity < 0) {
            throw new IllegalArgumentException("Stock cannot be negative.");
        }

        if (!"PHYSICAL".equals(productType)
                && !"DIGITAL".equals(productType)
                && !"SUBSCRIPTION".equals(productType)) {
            throw new IllegalArgumentException("Invalid product type.");
        }

        String sql = "INSERT INTO products " +
                "(product_name, description, category, price, " +
                "stock_quantity, product_type) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(
                             sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, product.getProductName());
            statement.setString(2, product.getDescription());
            statement.setString(3, category);
            statement.setDouble(4, product.getPrice());
            statement.setInt(5, stockQuantity);
            statement.setString(6, productType);

            statement.executeUpdate();

            try (var keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }

        throw new SQLException("Product insertion failed.");
    }
    // Reduce stock when a customer creates an order.
    public void reduceStock(Connection connection,
                            int productId, int quantity)
            throws SQLException {

        String sql = """
                UPDATE products
                SET stock_quantity = stock_quantity - ?
                WHERE product_id = ?
                AND product_type = 'PHYSICAL'
                AND stock_quantity >= ?
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, quantity);
            statement.setInt(2, productId);
            statement.setInt(3, quantity);

            int rowsUpdated = statement.executeUpdate();

            if (rowsUpdated == 0) {
                throw new SQLException(
                        "Insufficient stock for product ID: " + productId
                );
            }
        }
    }

    // Restore stock if payment fails.
    public void restoreStock(Connection connection,
                             int productId, int quantity)
            throws SQLException {

        String sql = """
                UPDATE products
                SET stock_quantity = stock_quantity + ?
                WHERE product_id = ?
                AND product_type = 'PHYSICAL'
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, quantity);
            statement.setInt(2, productId);

            int rowsUpdated = statement.executeUpdate();

            if (rowsUpdated == 0) {
                throw new SQLException(
                        "Unable to restore stock for product ID: " + productId
                );
            }
        }
    }
}
