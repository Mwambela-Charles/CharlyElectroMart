package com.electromart.repository;

import com.electromart.database.DatabaseConnection;
import com.electromart.order.OrderItem;
import com.electromart.order.OrderStatus;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

public class OrderRepository {

    public int saveOrder(int customerId, List<OrderItem> items,
                         double discountAmount, OrderStatus status)
            throws SQLException {

        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException(
                    "An order must contain at least one item.");
        }

        if (discountAmount < 0) {
            throw new IllegalArgumentException(
                    "Discount cannot be negative.");
        }

        if (status == null) {
            throw new IllegalArgumentException(
                    "Order status is required.");
        }

        double subtotal = 0;

        for (OrderItem item : items) {
            subtotal += item.getSubtotal();
        }

        if (discountAmount > subtotal) {
            throw new IllegalArgumentException(
                    "Discount cannot exceed the order subtotal.");
        }

        double totalAmount = subtotal - discountAmount;

        String orderSql = "INSERT INTO orders " +
                "(user_id, order_date, total_amount, " +
                "discount_amount, order_status) " +
                "VALUES (?, ?, ?, ?, ?)";

        String itemSql = "INSERT INTO order_items " +
                "(order_id, product_id, quantity, unit_price, subtotal) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {
                int orderId;

                try (PreparedStatement orderStatement =
                             connection.prepareStatement(
                                     orderSql, Statement.RETURN_GENERATED_KEYS)) {

                    orderStatement.setInt(1, customerId);
                    orderStatement.setTimestamp(
                            2, Timestamp.valueOf(LocalDateTime.now()));
                    orderStatement.setDouble(3, totalAmount);
                    orderStatement.setDouble(4, discountAmount);
                    orderStatement.setString(5, status.name());

                    orderStatement.executeUpdate();

                    try (ResultSet keys =
                                 orderStatement.getGeneratedKeys()) {
                        if (!keys.next()) {
                            throw new SQLException(
                                    "Order creation failed.");
                        }

                        orderId = keys.getInt(1);
                    }
                }

                try (PreparedStatement itemStatement =
                             connection.prepareStatement(itemSql)) {

                    for (OrderItem item : items) {
                        itemStatement.setInt(1, orderId);
                        itemStatement.setInt(
                                2, item.getProduct().getProductId());
                        itemStatement.setInt(3, item.getQuantity());
                        itemStatement.setDouble(4, item.getUnitPrice());
                        itemStatement.setDouble(5, item.getSubtotal());

                        itemStatement.addBatch();
                    }

                    itemStatement.executeBatch();
                }

                connection.commit();
                return orderId;

            } catch (SQLException | RuntimeException exception) {
                connection.rollback();
                throw exception;

            } finally {
                connection.setAutoCommit(true);
            }
        }
    }
}
///It saves the order and its items together in one database transaction. If saving an order item fails, the order insertion is rolled back as well.