
package com.electromart.service;

import com.electromart.order.OrderItem;
import com.electromart.order.OrderStatus;
import com.electromart.repository.OrderRepository;

import java.sql.SQLException;
import java.util.List;

public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService() {
        this.orderRepository = new OrderRepository();
    }

    public int placeOrder(int customerId,
                          List<OrderItem> items,
                          double discountAmount,
                          OrderStatus status)
            throws SQLException {

        if (customerId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid customer ID.");
        }

        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException(
                    "Cannot place an empty order.");
        }

        if (discountAmount < 0) {
            throw new IllegalArgumentException(
                    "Discount cannot be negative.");
        }

        double subtotal = calculateSubtotal(items);

        if (discountAmount > subtotal) {
            throw new IllegalArgumentException(
                    "Discount cannot exceed the subtotal.");
        }

        if (status == null) {
            throw new IllegalArgumentException(
                    "Order status is required.");
        }

        return orderRepository.saveOrder(
                customerId,
                items,
                discountAmount,
                status
        );
    }

    public double calculateSubtotal(List<OrderItem> items) {

        if (items == null || items.isEmpty()) {
            return 0;
        }

        double subtotal = 0;

        for (OrderItem item : items) {

            if (item == null) {
                throw new IllegalArgumentException(
                        "Order cannot contain a null item.");
            }

            subtotal += item.getSubtotal();
        }

        return subtotal;
    }

    public double calculateTotal(List<OrderItem> items,
                                 double discountAmount) {

        double subtotal = calculateSubtotal(items);

        if (discountAmount < 0 || discountAmount > subtotal) {
            throw new IllegalArgumentException(
                    "Invalid discount amount.");
        }

        return subtotal - discountAmount;
    }
}
/*
*- Encapsulation: Repository objects are private fields.
- Abstraction: Services hide database implementation details.
- Composition: Services work with repository objects.
- Business logic: Cart totals, order totals, and discount validation are handled separately from SQL.
 */