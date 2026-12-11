package com.electromart.repository;

import com.electromart.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CartRepository {

    public int createCart(int customerId) throws SQLException {

        String sql = "INSERT INTO shopping_carts (user_id) VALUES (?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setInt(1, customerId);
            statement.executeUpdate();

            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }

        throw new SQLException("Shopping cart creation failed.");
    }

    public void addCartItem(int cartId, int productId,
                            int quantity, double unitPrice)
            throws SQLException {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero.");
        }

        if (unitPrice < 0) {
            throw new IllegalArgumentException(
                    "Unit price cannot be negative.");
        }

        String sql = "INSERT INTO cart_items " +
                "(cart_id, product_id, quantity, unit_price) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, cartId);
            statement.setInt(2, productId);
            statement.setInt(3, quantity);
            statement.setDouble(4, unitPrice);

            statement.executeUpdate();
        }
    }

    public void removeCartItem(int cartId, int productId)
            throws SQLException {

        String sql = "DELETE FROM cart_items " +
                "WHERE cart_id = ? AND product_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, cartId);
            statement.setInt(2, productId);

            statement.executeUpdate();
        }
    }
    public void clearCartItems(int cartId) throws SQLException {

        String sql = """
            DELETE FROM cart_items
            WHERE cart_id = ?
            """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, cartId);
            statement.executeUpdate();
        }
    }
}