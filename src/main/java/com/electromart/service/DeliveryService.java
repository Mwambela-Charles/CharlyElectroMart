
package com.electromart.service;

import com.electromart.delivery.Delivery;
import com.electromart.delivery.DeliveryStatus;
import com.electromart.repository.DeliveryRepository;

import java.sql.SQLException;

public class DeliveryService {

    private final DeliveryRepository deliveryRepository;

    public DeliveryService() {
        this.deliveryRepository = new DeliveryRepository();
    }

    public void processDelivery(int orderId,
                                Delivery delivery,
                                String deliveryAddress,
                                DeliveryStatus status)
            throws SQLException {

        if (orderId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid order ID.");
        }

        if (delivery == null) {
            throw new IllegalArgumentException(
                    "Delivery method is required.");
        }

        if (deliveryAddress == null
                || deliveryAddress.isBlank()) {
            throw new IllegalArgumentException(
                    "Delivery address or email is required.");
        }

        if (status == null) {
            throw new IllegalArgumentException(
                    "Delivery status is required.");
        }

        delivery.processDelivery();

        deliveryRepository.saveDelivery(
                orderId,
                delivery,
                deliveryAddress,
                status
        );

        System.out.println("Delivery record saved successfully.");
        System.out.println("Delivery Method: "
                + delivery.getDeliveryMethod());
        System.out.println("Tracking Number: "
                + delivery.getTrackingNumber());
    }
}
/*
- Interfaces: Payment and Delivery.
- Polymorphism: Multiple payment and delivery implementations.
- Encapsulation: Services manage their repository dependencies.
- Abstraction: Services hide the database-saving details.
 */
