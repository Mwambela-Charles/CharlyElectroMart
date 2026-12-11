
package com.electromart.repository;

import com.electromart.database.DatabaseConnection;
import com.electromart.delivery.Delivery;
import com.electromart.delivery.DeliveryStatus;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeliveryRepository {

    public void saveDelivery(int orderId, Delivery delivery,
                             String deliveryAddress,
                             DeliveryStatus status)
            throws SQLException {

        if (delivery == null) {
            throw new IllegalArgumentException(
                    "Delivery cannot be null.");
        }

        if (status == null) {
            throw new IllegalArgumentException(
                    "Delivery status is required.");
        }

        String method = delivery.getDeliveryMethod();

        String deliveryMethod;

        if (method.equalsIgnoreCase("Physical Delivery")) {
            deliveryMethod = "PHYSICAL_DELIVERY";

        } else if (method.equalsIgnoreCase("Digital Delivery")) {
            deliveryMethod = "DIGITAL_DELIVERY";

        } else if (method.equalsIgnoreCase("Subscription Activation")) {
            deliveryMethod = "SUBSCRIPTION_ACTIVATION";

        } else {
            throw new IllegalArgumentException(
                    "Unsupported delivery method: " + method);
        }

        if (deliveryAddress == null || deliveryAddress.isBlank()) {
            throw new IllegalArgumentException(
                    "Delivery address or customer email is required.");
        }

        // The database uses DELIVERED for completed digital deliveries.
        String databaseStatus = status.name();

        if (databaseStatus.equals("COMPLETED")) {
            databaseStatus = "DELIVERED";
        }

        String sql = "INSERT INTO deliveries " +
                "(order_id, delivery_method, delivery_address, " +
                "tracking_number, delivery_status) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, orderId);
            statement.setString(2, deliveryMethod);
            statement.setString(3, deliveryAddress);
            statement.setString(
                    4, delivery.getTrackingNumber());
            statement.setString(5, databaseStatus);

            statement.executeUpdate();
        }
    }
}
