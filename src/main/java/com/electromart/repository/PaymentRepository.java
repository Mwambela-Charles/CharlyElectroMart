
package com.electromart.repository;

import com.electromart.database.DatabaseConnection;
import com.electromart.payment.Payment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PaymentRepository {

    public void savePayment(int orderId, Payment payment,
                            double amount, boolean successful)
            throws SQLException {

        if (payment == null) {
            throw new IllegalArgumentException(
                    "Payment cannot be null.");
        }

        if (amount < 0) {
            throw new IllegalArgumentException(
                    "Payment amount cannot be negative.");
        }

        String method = payment.getPaymentMethod();

        String paymentMethod;

        if (method.equalsIgnoreCase("M-Pesa")
                || method.equalsIgnoreCase("MPESA")) {
            paymentMethod = "MPESA";

        } else if (method.equalsIgnoreCase("Bank Transfer")) {
            paymentMethod = "BANK_TRANSFER";

        } else {
            throw new IllegalArgumentException(
                    "Unsupported payment method: " + method);
        }

        String sql = "INSERT INTO payments " +
                "(order_id, payment_method, transaction_reference, " +
                "amount, payment_status) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, orderId);
            statement.setString(2, paymentMethod);
            statement.setString(
                    3, payment.getTransactionReference());
            statement.setDouble(4, amount);
            statement.setString(
                    5, successful ? "SUCCESSFUL" : "FAILED");

            statement.executeUpdate();
        }
    }
}
