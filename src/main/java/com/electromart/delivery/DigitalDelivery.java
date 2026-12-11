
package com.electromart.delivery;

public class DigitalDelivery implements Delivery {

    private String emailAddress;
    private String downloadLink;
    private String trackingNumber;

    public DigitalDelivery(String emailAddress, String downloadLink) {
        this.emailAddress = emailAddress;
        this.downloadLink = downloadLink;
    }

    @Override
    public void processDelivery() {

        if (emailAddress == null ||
                !emailAddress.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            System.out.println("Invalid email address.");
            return;
        }

        if (downloadLink == null || downloadLink.isBlank()) {
            System.out.println("Download link is unavailable.");
            return;
        }

        trackingNumber = "EM-DIGITAL-" +
                java.util.UUID.randomUUID().toString()
                        .substring(0, 8).toUpperCase();

        System.out.println("Digital delivery processed.");
        System.out.println("Customer Email: " + emailAddress);
        System.out.println("Download Link: " + downloadLink);
        System.out.println("Reference: " + trackingNumber);
        System.out.println("Delivery Status: COMPLETED");
    }

    @Override
    public String getDeliveryMethod() {
        return "Digital Delivery";
    }

    @Override
    public String getTrackingNumber() {
        return trackingNumber;
    }
}
