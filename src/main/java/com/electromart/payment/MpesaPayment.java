
package com.electromart.payment;

import java.util.UUID;

public class MpesaPayment implements Payment {

    private String phoneNumber;
    private String transactionReference;

    public MpesaPayment(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public boolean processPayment(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid payment amount.");
            return false;
        }

        if (phoneNumber == null ||
                !phoneNumber.matches("\\+?254[17]\\d{8}")) {
            System.out.println("Invalid M-Pesa phone number.");
            return false;
        }

        transactionReference = "MPESA-" +
                UUID.randomUUID().toString()
                        .substring(0, 8).toUpperCase();

        System.out.println("M-Pesa payment initiated.");
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Amount: KES " + amount);
        System.out.println("Reference: " + transactionReference);

        System.out.println("DEMO ONLY: Payment is simulated, not actually charged.");

        return true;
    }

    @Override
    public String getPaymentMethod() {
        return "M-Pesa";
    }

    @Override
    public String getTransactionReference() {
        return transactionReference;
    }
}
