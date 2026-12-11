
package com.electromart.app;

import com.electromart.delivery.Delivery;
import com.electromart.delivery.PhysicalDelivery;
import com.electromart.delivery.DigitalDelivery;
import com.electromart.delivery.SubscriptionDelivery;
import com.electromart.delivery.DeliveryStatus;
import com.electromart.service.DeliveryService;
import com.electromart.util.InputHelper;

public class DeliveryMenu {

    private final InputHelper input;
    private final DeliveryService deliveryService;

    public DeliveryMenu(InputHelper input) {
        this.input = input;
        this.deliveryService = new DeliveryService();
    }

    public Delivery processDelivery(int orderId) {

        System.out.println("\n========== DELIVERY OPTIONS ==========");
        System.out.println("1. Physical Delivery");
        System.out.println("2. Digital Delivery");
        System.out.println("3. Subscription Activation");

        int choice = input.readInt("Select delivery method: ");

        Delivery delivery;
        String address = null;

        switch (choice) {

            case 1:
                address = input.readNonEmptyString(
                        "Enter delivery address: "
                );

                delivery = new PhysicalDelivery(address);
                break;

            case 2:
                String digitalEmail = input.readNonEmptyString(
                        "Enter delivery email: "
                );

                String downloadLink = input.readNonEmptyString(
                        "Enter download link: "
                );

                delivery = new DigitalDelivery(
                        digitalEmail,
                        downloadLink
                );
                break;

            case 3:
                String subscriptionEmail = input.readNonEmptyString(
                        "Enter subscription email: "
                );

                String period = input.readNonEmptyString(
                        "Enter subscription period: "
                );

                delivery = new SubscriptionDelivery(
                        subscriptionEmail,
                        period
                );
                break;

            default:
                System.out.println("Invalid delivery option.");
                return null;
        }

        try {
            deliveryService.processDelivery(
                    orderId,
                    delivery,
                    address,
                    DeliveryStatus.PROCESSING
            );

            System.out.println("Delivery processing started.");
            System.out.println(
                    "Delivery method: " + delivery.getDeliveryMethod()
            );
            System.out.println(
                    "Tracking/activation reference: "
                            + delivery.getTrackingNumber()
            );

            return delivery;

        } catch (Exception e) {
            System.out.println("Unable to process delivery.");
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }
}
