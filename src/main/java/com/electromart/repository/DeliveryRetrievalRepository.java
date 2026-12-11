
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

public class DeliveryRetrievalRepository {

    public List<Map<String, Object>> getDeliveriesByOrder(int orderId)
            throws SQLException {

        List<Map<String, Object>> deliveries = new ArrayList<>();

        String sql = "SELECT order_id, delivery_method, " +
                "delivery_address, tracking_number, " +
                "delivery_status, delivery_date " +
                "FROM deliveries WHERE order_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, orderId);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    Map<String, Object> delivery = new LinkedHashMap<>();

                    delivery.put("orderId",
                            result.getInt("order_id"));

                    delivery.put("deliveryMethod",
                            result.getString("delivery_method"));

                    delivery.put("deliveryAddress",
                            result.getString("delivery_address"));

                    delivery.put("trackingNumber",
                            result.getString("tracking_number"));

                    delivery.put("deliveryStatus",
                            result.getString("delivery_status"));

                    delivery.put("deliveryDate",
                            result.getTimestamp("delivery_date"));

                    deliveries.add(delivery);
                }
            }
        }

        return deliveries;
    }

    public void displayDeliveries(int orderId) throws SQLException {

        List<Map<String, Object>> deliveries =
                getDeliveriesByOrder(orderId);

        if (deliveries.isEmpty()) {
            System.out.println("No delivery records found for this order.");
            return;
        }

        System.out.println("\n========== DELIVERY INFORMATION ==========");

        for (Map<String, Object> delivery : deliveries) {

            System.out.println("------------------------------------------");
            System.out.println("Order ID: " + delivery.get("orderId"));
            System.out.println("Method: " + delivery.get("deliveryMethod"));
            System.out.println("Address/Email: " +
                    delivery.get("deliveryAddress"));
            System.out.println("Tracking Number: " +
                    delivery.get("trackingNumber"));
            System.out.println("Status: " + delivery.get("deliveryStatus"));
            System.out.println("Date: " + delivery.get("deliveryDate"));
        }

        System.out.println("------------------------------------------");
    }
}
