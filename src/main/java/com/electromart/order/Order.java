
package com.electromart.order;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private int orderId;
    private int customerId;
    private LocalDateTime orderDate;
    private List<OrderItem> orderItems;
    private double discountAmount;
    private OrderStatus orderStatus;

  //the constructor
    public Order(int orderId, int customerId) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.orderDate = LocalDateTime.now();
        this.orderItems = new ArrayList<>();
        this.discountAmount = 0.0;
        this.orderStatus = OrderStatus.PENDING;
    }

    public int getOrderId() {
        return orderId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public List<OrderItem> getOrderItems() {
        return new ArrayList<>(orderItems);
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        if (orderStatus == null) {
            throw new IllegalArgumentException("Order status cannot be null.");
        }

        this.orderStatus = orderStatus;
    }

    public void addOrderItem(OrderItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Order item cannot be null.");
        }

        orderItems.add(item);
    }

    public void setDiscountAmount(double discountAmount) {
        if (discountAmount < 0 || discountAmount > calculateSubtotal()) {
            throw new IllegalArgumentException("Invalid discount amount.");
        }

        this.discountAmount = discountAmount;
    }

    public double calculateSubtotal() {
        double subtotal = 0;

        for (OrderItem item : orderItems) {
            subtotal += item.getSubtotal();
        }

        return subtotal;
    }

    public double calculateTotal() {
        return calculateSubtotal() - discountAmount;
    }

    public void displayOrder() {
        System.out.println("\n========== ELECTROMART ORDER ==========");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Order Date: " + orderDate);
        System.out.println("Status: " + orderStatus);

        for (OrderItem item : orderItems) {
            item.displayOrderItem();
            System.out.println("--------------------------------");
        }

        System.out.println("Subtotal: KES " + calculateSubtotal());
        System.out.println("Discount: KES " + discountAmount);
        System.out.println("TOTAL: KES " + calculateTotal());
        System.out.println("****=====*****^=======&&&===");
    }


    public double getDiscountAmount() {
        return discountAmount;
    }

}
