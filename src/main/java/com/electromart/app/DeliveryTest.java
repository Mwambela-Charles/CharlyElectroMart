
package com.electromart.app;

import com.electromart.delivery.Delivery;
import com.electromart.delivery.PhysicalDelivery;
import com.electromart.delivery.DigitalDelivery;
import com.electromart.delivery.SubscriptionDelivery;

public class DeliveryTest {

    public static void main(String[] args) {

        // Test 1: Physical Delivery
        System.out.println("===== PHYSICAL DELIVERY =====");

        Delivery physical = new PhysicalDelivery(
                "Juja, Kiambu County, Kenya"
        );

        physical.processDelivery();

        System.out.println("Method: " +
                physical.getDeliveryMethod());

        System.out.println("Reference: " +
                physical.getTrackingNumber());


        // Test 2: Digital Delivery
        System.out.println("\n===== DIGITAL DELIVERY =====");

        Delivery digital = new DigitalDelivery(
                "customer@example.com",
                "https://electromart.example/download/software"
        );

        digital.processDelivery();

        System.out.println("Method: " +
                digital.getDeliveryMethod());

        System.out.println("Reference: " +
                digital.getTrackingNumber());


        // Test 3: Subscription Activation
        System.out.println("\n===== SUBSCRIPTION ACTIVATION =====");

        Delivery subscription = new SubscriptionDelivery(
                "customer@example.com",
                "12 Months"
        );

        subscription.processDelivery();

        System.out.println("Method: " +
                subscription.getDeliveryMethod());

        System.out.println("Reference: " +
                subscription.getTrackingNumber());
    }
}
