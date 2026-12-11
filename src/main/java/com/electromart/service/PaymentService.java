
package com.electromart.service;

import com.electromart.payment.Payment;
import com.electromart.repository.PaymentRepository;

import java.sql.SQLException;

public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService() {
        this.paymentRepository = new PaymentRepository();
    }

    public boolean processPayment(int orderId, Payment payment,
                                  double amount)
            throws SQLException {

        if (orderId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid order ID.");
        }

        if (payment == null) {
            throw new IllegalArgumentException(
                    "Payment method is required.");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Payment amount must be greater than zero.");
        }

        boolean successful = payment.processPayment(amount);

        paymentRepository.savePayment(
                orderId,
                payment,
                amount,
                successful
        );

        if (successful) {
            System.out.println("Payment successful!");
            System.out.println("Payment Method: "
                    + payment.getPaymentMethod());
            System.out.println("Transaction Reference: "
                    + payment.getTransactionReference());
        } else {
            System.out.println("Payment failed.");
        }

        return successful;
    }
}
