
package com.electromart.payment;

import java.util.UUID;

public class BankTransferPayment implements Payment {

    private String accountName;
    private String bankName;
    private String transactionReference;

    public BankTransferPayment(String accountName, String bankName) {
        this.accountName = accountName;
        this.bankName = bankName;
    }

    @Override
    public boolean processPayment(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid payment amount.");
            return false;
        }

        if (accountName == null || accountName.isBlank()
                || bankName == null || bankName.isBlank()) {
            System.out.println("Invalid bank account details.");
            return false;
        }

        transactionReference = "BANK-" +
                UUID.randomUUID().toString()
                        .substring(0, 8).toUpperCase();

        System.out.println("Bank transfer initiated.");
        System.out.println("Account Name: " + accountName);
        System.out.println("Bank: " + bankName);
        System.out.println("Amount: KES " + amount);
        System.out.println("Reference: " + transactionReference);

        System.out.println("DEMO ONLY: Transfer is simulated, not actually processed.");

        return true;
    }

    @Override
    public String getPaymentMethod() {
        return "Bank Transfer";
    }

    @Override
    public String getTransactionReference() {
        return transactionReference;
    }
}
