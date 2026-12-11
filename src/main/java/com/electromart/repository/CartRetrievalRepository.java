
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

public class CartRetrievalRepository {

    public Integer findCartIdByCustomer(int customerId)
            throws SQLException {

        String sql = "SELECT cart_id FROM shopping_carts " +
                "WHERE user_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, customerId);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return result.getInt("cart_id");
                }
            }
        }

        return null;
    }

    public List<Map<String, Object>> getCartItems(int cartId)
            throws SQLException {

        List<Map<String, Object>> items = new ArrayList<>();

        String sql = "SELECT ci.product_id, p.product_name, " +
                "p.category, ci.quantity, ci.unit_price, " +
                "(ci.quantity * ci.unit_price) AS subtotal " +
                "FROM cart_items ci " +
                "JOIN products p ON ci.product_id = p.product_id " +
                "WHERE ci.cart_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, cartId);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    Map<String, Object> item = new LinkedHashMap<>();

                    item.put("productId",
                            result.getInt("product_id"));

                    item.put("productName",
                            result.getString("product_name"));

                    item.put("category",
                            result.getString("category"));

                    item.put("quantity",
                            result.getInt("quantity"));

                    item.put("unitPrice",
                            result.getBigDecimal("unit_price"));

                    item.put("subtotal",
                            result.getBigDecimal("subtotal"));

                    items.add(item);
                }
            }
        }

        return items;
    }

    public void displayCartItems(int cartId) throws SQLException {

        List<Map<String, Object>> items = getCartItems(cartId);

        if (items.isEmpty()) {
            System.out.println("Your shopping cart is empty.");
            return;
        }

        System.out.println("\n========== SHOPPING CART ==========");

        for (Map<String, Object> item : items) {

            System.out.println("-----------------------------------");
            System.out.println("Product: " + item.get("productName"));
            System.out.println("Category: " + item.get("category"));
            System.out.println("Quantity: " + item.get("quantity"));
            System.out.println("Unit Price: KES " + item.get("unitPrice"));
            System.out.println("Subtotal: KES " + item.get("subtotal"));
        }

        System.out.println("-----------------------------------");
    }
}
