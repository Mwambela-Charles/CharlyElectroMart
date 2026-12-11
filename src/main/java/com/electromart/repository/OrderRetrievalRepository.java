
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

public class OrderRetrievalRepository {

    public List<Map<String, Object>> getCustomerOrders(int customerId)
            throws SQLException {

        List<Map<String, Object>> orders = new ArrayList<>();

        String sql = "SELECT order_id, order_date, total_amount, " +
                "discount_amount, order_status " +
                "FROM orders WHERE user_id = ? " +
                "ORDER BY order_date DESC";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, customerId);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    Map<String, Object> order = new LinkedHashMap<>();

                    order.put("orderId",
                            result.getInt("order_id"));

                    order.put("orderDate",
                            result.getTimestamp("order_date"));

                    order.put("totalAmount",
                            result.getBigDecimal("total_amount"));

                    order.put("discountAmount",
                            result.getBigDecimal("discount_amount"));

                    order.put("orderStatus",
                            result.getString("order_status"));

                    orders.add(order);
                }
            }
        }

        return orders;
    }

    public List<Map<String, Object>> getOrderItems(int orderId)
            throws SQLException {

        List<Map<String, Object>> items = new ArrayList<>();

        String sql = "SELECT oi.product_id, p.product_name, " +
                "oi.quantity, oi.unit_price, oi.subtotal " +
                "FROM order_items oi " +
                "JOIN products p ON oi.product_id = p.product_id " +
                "WHERE oi.order_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, orderId);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    Map<String, Object> item = new LinkedHashMap<>();

                    item.put("productId",
                            result.getInt("product_id"));

                    item.put("productName",
                            result.getString("product_name"));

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

    public void displayCustomerOrders(int customerId)
            throws SQLException {

        List<Map<String, Object>> orders =
                getCustomerOrders(customerId);

        if (orders.isEmpty()) {
            System.out.println("No previous orders found.");
            return;
        }

        System.out.println("\n========== CUSTOMER ORDER HISTORY ==========");

        for (Map<String, Object> order : orders) {

            System.out.println("--------------------------------------------");
            System.out.println("Order ID: " + order.get("orderId"));
            System.out.println("Order Date: " + order.get("orderDate"));
            System.out.println("Discount: KES " + order.get("discountAmount"));
            System.out.println("Total: KES " + order.get("totalAmount"));
            System.out.println("Status: " + order.get("orderStatus"));
        }

        System.out.println("--------------------------------------------");
    }
}
