
package com.electromart.app;

import com.electromart.payment.Payment;
import com.electromart.payment.MpesaPayment;
import com.electromart.payment.BankTransferPayment;

public class PaymentTest {

    public static void main(String[] args) {

        double amount = 170000.00;

        // Test M-Pesa payment
        System.out.println("===== M-PESA PAYMENT =====");

        Payment mpesa = new MpesaPayment("+254712345678");

        boolean mpesaResult = mpesa.processPayment(amount);

        System.out.println("Payment Method: " +
                mpesa.getPaymentMethod());

        System.out.println("Payment Successful: " +
                mpesaResult);

        System.out.println();

        // Test Bank Transfer
        System.out.println("===== BANK TRANSFER =====");

        Payment bank = new BankTransferPayment(
                "John Kamau",
                "Equity Bank"
        );

        boolean bankResult = bank.processPayment(amount);

        System.out.println("Payment Method: " +
                bank.getPaymentMethod());

        System.out.println("Payment Successful: " +
                bankResult);
    }
}
