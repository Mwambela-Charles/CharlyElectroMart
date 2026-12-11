
package com.electromart.app;

import com.electromart.payment.Payment;
import com.electromart.payment.MpesaPayment;
import com.electromart.payment.BankTransferPayment;
import com.electromart.service.PaymentService;
import com.electromart.util.InputHelper;

import java.math.BigDecimal;

public class PaymentMenu {

    private final InputHelper input;
    private final PaymentService paymentService;

    public PaymentMenu(InputHelper input) {
        this.input = input;
        this.paymentService = new PaymentService();
    }

    public Payment processPayment(int orderId, BigDecimal amount) {

        System.out.println("\n========== PAYMENT OPTIONS ==========");
        System.out.println("Order ID: " + orderId);
        System.out.println("Amount: KES " + amount);
        System.out.println("1. M-Pesa");
        System.out.println("2. Bank Transfer");

        int choice = input.readInt("Select payment method: ");

        Payment payment;

        switch (choice) {

            case 1:
                String phone = input.readNonEmptyString(
                        "Enter M-Pesa phone number (+254...): "
                );

                payment = new MpesaPayment(phone);
                break;

            case 2:
                String accountName = input.readNonEmptyString(
                        "Enter bank account name: "
                );

                String bankName = input.readNonEmptyString(
                        "Enter bank name: "
                );

                payment = new BankTransferPayment(
                        accountName,
                        bankName
                );
                break;

            default:
                System.out.println("Invalid payment option.");
                return null;
        }

        try {
            boolean successful = paymentService.processPayment(
                    orderId,
                    payment,
                    amount.doubleValue()
            );

            if (successful) {
                System.out.println("Payment successful!");
                System.out.println(
                        "Payment method: " + payment.getPaymentMethod()
                );
                System.out.println(
                        "Transaction reference: "
                                + payment.getTransactionReference()
                );

                return payment;
            }

            System.out.println("Payment was unsuccessful.");
            return null;

        } catch (Exception e) {
            System.out.println("Payment processing failed.");
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }
}
