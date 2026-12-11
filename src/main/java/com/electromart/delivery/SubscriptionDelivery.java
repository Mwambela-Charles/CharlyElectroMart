
package com.electromart.delivery;

import java.util.UUID;

public class SubscriptionDelivery implements Delivery {

    private String customerEmail;
    private String subscriptionPeriod;
    private String activationReference;

    public SubscriptionDelivery(String customerEmail,
                                String subscriptionPeriod) {
        this.customerEmail = customerEmail;
        this.subscriptionPeriod = subscriptionPeriod;
    }

    @Override
    public void processDelivery() {

        if (customerEmail == null ||
                !customerEmail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            System.out.println("Invalid customer email.");
            return;
        }

        if (subscriptionPeriod == null ||
                subscriptionPeriod.isBlank()) {
            System.out.println("Invalid subscription period.");
            return;
        }

        activationReference = "EM-SUB-" +
                UUID.randomUUID().toString()
                        .substring(0, 8).toUpperCase();

        System.out.println("Subscription activated.");
        System.out.println("Customer Email: " + customerEmail);
        System.out.println("Subscription Period: " + subscriptionPeriod);
        System.out.println("Activation Reference: " + activationReference);
        System.out.println("Activation Status: COMPLETED");
    }

    @Override
    public String getDeliveryMethod() {
        return "Subscription Activation";
    }

    @Override
    public String getTrackingNumber() {
        return activationReference;
    }
}
