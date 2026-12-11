
package com.electromart.delivery;

import java.util.UUID;

public class PhysicalDelivery implements Delivery {

    private String deliveryAddress;
    private String trackingNumber;

    public PhysicalDelivery(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    @Override
    public void processDelivery() {

        if (deliveryAddress == null || deliveryAddress.isBlank()) {
            System.out.println("Invalid delivery address.");
            return;
        }

        trackingNumber = "EM-PHYSICAL-" +
                UUID.randomUUID().toString()
                        .substring(0, 8).toUpperCase();

        System.out.println("Physical delivery arranged.");
        System.out.println("Delivery Address: " + deliveryAddress);
        System.out.println("Tracking Number: " + trackingNumber);
        System.out.println("Delivery Status: PROCESSING");
    }

    @Override
    public String getDeliveryMethod() {
        return "Physical Delivery";
    }

    @Override
    public String getTrackingNumber() {
        return trackingNumber;
    }
}
