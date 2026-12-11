
package com.electromart.service;

import com.electromart.database.DatabaseConnection;
import com.electromart.order.Order;
import com.electromart.order.OrderItem;
import com.electromart.order.OrderStatus;
import com.electromart.model.product.Product;
import com.electromart.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CheckoutService {

    private final ProductRepository productRepository =
            new ProductRepository();

    public BigDecimal calculateCartSubtotal(int cartId)
            throws SQLException {

        String sql = """
                SELECT COALESCE(SUM(quantity * unit_price), 0)
                FROM cart_items
                WHERE cart_id = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, cartId);

            try (ResultSet resultSet = statement.executeQuery()) {
                resultSet.next();
                return resultSet.getBigDecimal(1);
            }
        }
    }

    public int createOrder(int customerId, int cartId)
            throws SQLException {

        if (customerId <= 0 || cartId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid customer or cart ID."
            );
        }

        String cartSql = """
            SELECT ci.product_id, ci.quantity, ci.unit_price,
                   p.product_type
            FROM cart_items ci
            JOIN products p ON ci.product_id = p.product_id
            WHERE ci.cart_id = ?
            FOR UPDATE
            """;

        String orderSql = """
            INSERT INTO orders
            (user_id, total_amount, discount_amount, order_status)
            VALUES (?, ?, ?, 'PENDING')
            """;

        String itemSql = """
            INSERT INTO order_items
            (order_id, product_id, quantity, unit_price, subtotal)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {
                BigDecimal total = BigDecimal.ZERO;
                List<CartLine> cartLines = new ArrayList<>();

                // Read cart items and lock the corresponding database rows.
                try (PreparedStatement statement =
                             connection.prepareStatement(cartSql)) {

                    statement.setInt(1, cartId);

                    try (ResultSet resultSet = statement.executeQuery()) {

                        while (resultSet.next()) {

                            int productId =
                                    resultSet.getInt("product_id");

                            int quantity =
                                    resultSet.getInt("quantity");

                            BigDecimal price =
                                    resultSet.getBigDecimal("unit_price");

                            String productType =
                                    resultSet.getString("product_type");

                            if (quantity <= 0 || price == null
                                    || price.signum() < 0) {
                                throw new SQLException(
                                        "Invalid cart item information."
                                );
                            }

                            BigDecimal subtotal = price.multiply(
                                    BigDecimal.valueOf(quantity)
                            );

                            total = total.add(subtotal);

                            cartLines.add(new CartLine(
                                    productId,
                                    quantity,
                                    price,
                                    productType
                            ));
                        }
                    }
                }

                if (cartLines.isEmpty()) {
                    throw new SQLException(
                            "Your shopping cart is empty."
                    );
                }

                // Reserve stock for physical products.
                for (CartLine item : cartLines) {

                    if ("PHYSICAL".equals(item.productType())) {

                        productRepository.reduceStock(
                                connection,
                                item.productId(),
                                item.quantity()
                        );

                    } else if (!"DIGITAL".equals(item.productType())
                            && !"SUBSCRIPTION".equals(item.productType())) {

                        throw new SQLException(
                                "Invalid product type."
                        );
                    }
                }

                // Create the order.
                int orderId;

                try (PreparedStatement statement =
                             connection.prepareStatement(
                                     orderSql,
                                     PreparedStatement.RETURN_GENERATED_KEYS
                             )) {

                    statement.setInt(1, customerId);
                    statement.setBigDecimal(2, total);
                    statement.setBigDecimal(3, BigDecimal.ZERO);

                    statement.executeUpdate();

                    try (ResultSet keys = statement.getGeneratedKeys()) {

                        if (!keys.next()) {
                            throw new SQLException(
                                    "Unable to generate order ID."
                            );
                        }

                        orderId = keys.getInt(1);
                    }
                }

                // Save all order items.
                try (PreparedStatement statement =
                             connection.prepareStatement(itemSql)) {

                    for (CartLine item : cartLines) {

                        BigDecimal subtotal = item.unitPrice().multiply(
                                BigDecimal.valueOf(item.quantity())
                        );

                        statement.setInt(1, orderId);
                        statement.setInt(2, item.productId());
                        statement.setInt(3, item.quantity());
                        statement.setBigDecimal(4, item.unitPrice());
                        statement.setBigDecimal(5, subtotal);

                        statement.addBatch();
                    }

                    statement.executeBatch();
                }

                connection.commit();

                return orderId;

            } catch (SQLException e) {

                connection.rollback();
                throw e;

            } finally {

                connection.setAutoCommit(true);
            }
        }
    }

    // Represents one item read from the shopping cart.
    private record CartLine(
            int productId,
            int quantity,
            BigDecimal unitPrice,
            String productType
    ) {}

    // Cancel an unpaid order and restore its reserved physical stock.
    public void cancelPendingOrderAndRestoreStock(int orderId)
            throws SQLException {

        String orderSql = """
            SELECT order_status
            FROM orders
            WHERE order_id = ?
            FOR UPDATE
            """;

        String itemsSql = """
            SELECT oi.product_id, oi.quantity, p.product_type
            FROM order_items oi
            JOIN products p ON oi.product_id = p.product_id
            WHERE oi.order_id = ?
            """;

        String updateSql = """
            UPDATE orders
            SET order_status = 'CANCELLED'
            WHERE order_id = ?
            AND order_status = 'PENDING'
            """;

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {
                // Check the current order status.
                String currentStatus;

                try (PreparedStatement statement =
                             connection.prepareStatement(orderSql)) {

                    statement.setInt(1, orderId);

                    try (ResultSet resultSet = statement.executeQuery()) {

                        if (!resultSet.next()) {
                            throw new SQLException("Order not found.");
                        }

                        currentStatus =
                                resultSet.getString("order_status");
                    }
                }

                // Avoid restoring stock more than once.
                if ("CANCELLED".equals(currentStatus)) {
                    connection.commit();
                    return;
                }

                if (!"PENDING".equals(currentStatus)) {
                    throw new SQLException(
                            "Only pending orders can be cancelled this way."
                    );
                }

                // Restore stock for physical products.
                try (PreparedStatement statement =
                             connection.prepareStatement(itemsSql)) {

                    statement.setInt(1, orderId);

                    try (ResultSet resultSet = statement.executeQuery()) {

                        while (resultSet.next()) {

                            int productId =
                                    resultSet.getInt("product_id");

                            int quantity =
                                    resultSet.getInt("quantity");

                            String productType =
                                    resultSet.getString("product_type");

                            if ("PHYSICAL".equals(productType)) {

                                productRepository.restoreStock(
                                        connection,
                                        productId,
                                        quantity
                                );
                            }
                        }
                    }
                }

                // Mark the order as cancelled.
                try (PreparedStatement statement =
                             connection.prepareStatement(updateSql)) {

                    statement.setInt(1, orderId);

                    int updated = statement.executeUpdate();

                    if (updated != 1) {
                        throw new SQLException(
                                "Unable to cancel the order."
                        );
                    }
                }

                connection.commit();

            } catch (SQLException e) {

                connection.rollback();
                throw e;

            } finally {

                connection.setAutoCommit(true);
            }
        }
    }

    ///to retrieve the actual saved order items, including the prices recorded at checkout

    public Order getOrderForReceipt(int orderId, int customerId)
            throws SQLException {

        String orderSql = """
            SELECT discount_amount, order_status
            FROM orders
            WHERE order_id = ? AND user_id = ?
            """;

        String itemsSql = """
            SELECT oi.product_id, p.product_name, p.description,
                   oi.quantity, oi.unit_price
            FROM order_items oi
            JOIN products p ON oi.product_id = p.product_id
            WHERE oi.order_id = ?
            """;

        Order order = new Order(orderId, customerId);

        try (Connection connection = DatabaseConnection.getConnection()) {

            try (PreparedStatement statement =
                         connection.prepareStatement(orderSql)) {

                statement.setInt(1, orderId);
                statement.setInt(2, customerId);

                try (ResultSet resultSet = statement.executeQuery()) {

                    if (!resultSet.next()) {
                        throw new SQLException("Order not found.");
                    }

                    order.setDiscountAmount(
                            resultSet.getBigDecimal("discount_amount")
                                    .doubleValue()
                    );

                    order.setOrderStatus(
                            OrderStatus.valueOf(
                                    resultSet.getString("order_status")
                            )
                    );
                }
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(itemsSql)) {

                statement.setInt(1, orderId);

                try (ResultSet resultSet = statement.executeQuery()) {

                    while (resultSet.next()) {

                        ReceiptProduct product = new ReceiptProduct(
                                resultSet.getInt("product_id"),
                                resultSet.getString("product_name"),
                                resultSet.getString("description"),
                                resultSet.getBigDecimal("unit_price")
                                        .doubleValue()
                        );

                        OrderItem item = new OrderItem(
                                product,
                                resultSet.getInt("quantity")
                        );

                        order.addOrderItem(item);
                    }
                }
            }
        }

        return order;
    }

    public void updateOrderStatus(int orderId, OrderStatus status)
            throws SQLException {

        String sql = """
            UPDATE orders
            SET order_status = ?
            WHERE order_id = ?
            """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, status.name());
            statement.setInt(2, orderId);

            statement.executeUpdate();
        }
    }

    private static class ReceiptProduct extends Product {

        public ReceiptProduct(int productId, String productName,
                              String description, double price) {

            super(productId, productName, description, price);
        }

        @Override
        public void displayDetails() {
            System.out.println(getProductName());
        }
    }

}
