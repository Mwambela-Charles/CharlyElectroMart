
package com.electromart.repository;

import com.electromart.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class PaymentRetrievalRepository {

    public List<Map<String, Object>> getPaymentsByOrder(int orderId)
            throws SQLException {

        List<Map<String, Object>> payments = new ArrayList<>();

        String sql = "SELECT order_id, payment_method, " +
                "transaction_reference, amount, payment_status, payment_date " +
                "FROM payments WHERE order_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, orderId);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    Map<String, Object> payment = new LinkedHashMap<>();

                    payment.put("orderId",
                            result.getInt("order_id"));

                    payment.put("paymentMethod",
                            result.getString("payment_method"));

                    payment.put("transactionReference",
                            result.getString("transaction_reference"));

                    payment.put("amount",
                            result.getBigDecimal("amount"));

                    payment.put("paymentStatus",
                            result.getString("payment_status"));

                    payment.put("paymentDate",
                            result.getTimestamp("payment_date"));

                    payments.add(payment);
                }
            }
        }

        return payments;
    }

    public void displayPayments(int orderId) throws SQLException {

        List<Map<String, Object>> payments =
                getPaymentsByOrder(orderId);

        if (payments.isEmpty()) {
            System.out.println("No payment records found for this order.");
            return;
        }

        System.out.println("\n========== PAYMENT HISTORY ==========");

        for (Map<String, Object> payment : payments) {

            System.out.println("-------------------------------------");
            System.out.println("Order ID: " + payment.get("orderId"));
            System.out.println("Method: " + payment.get("paymentMethod"));
            System.out.println("Reference: " +
                    payment.get("transactionReference"));
            System.out.println("Amount: KES " + payment.get("amount"));
            System.out.println("Status: " + payment.get("paymentStatus"));
            System.out.println("Date: " + payment.get("paymentDate"));
        }

        System.out.println("-------------------------------------");
    }
}
