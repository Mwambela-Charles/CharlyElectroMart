
package com.electromart.receipt;

import com.electromart.order.Order;
import com.electromart.order.OrderItem;

import java.time.format.DateTimeFormatter;

public class Receipt {

    private Order order;
    private String paymentMethod;
    private String transactionReference;
    private String deliveryMethod;

    public Receipt(Order order, String paymentMethod,
                   String transactionReference,
                   String deliveryMethod) {

        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null.");
        }

        this.order = order;
        this.paymentMethod = paymentMethod;
        this.transactionReference = transactionReference;
        this.deliveryMethod = deliveryMethod;
    }

    public void generateReceipt() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        System.out.println("\n");
        System.out.println("==================###**");
        System.out.println("             ELECTROMART");
        System.out.println("          CUSTOMER RECEIPT");
        System.out.println("==================###**");

        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Customer ID: " + order.getCustomerId());

        System.out.println("Date: " +
                order.getOrderDate().format(formatter));

        System.out.println("Order Status: " + order.getOrderStatus());

        System.out.println("------------------------------------------");
        System.out.println("PURCHASED PRODUCTS");
        System.out.println("------------------------------------------");

        for (OrderItem item : order.getOrderItems()) {

            System.out.println("Product: " +
                    item.getProduct().getProductName());

            System.out.println("Quantity: " + item.getQuantity());

            System.out.println("Unit Price: KES " +
                    item.getUnitPrice());

            System.out.println("Subtotal: KES " +
                    item.getSubtotal());

            System.out.println("------------------------------------------");
        }

        System.out.println("Subtotal: KES " +
                order.calculateSubtotal());

        System.out.println("Discount: KES " +
                order.getDiscountAmount());

        System.out.println("TOTAL PAID: KES " +
                order.calculateTotal());

        System.out.println("------------------------------------------");

        System.out.println("Payment Method: " + paymentMethod);

        System.out.println("Transaction Reference: " +
                transactionReference);

        System.out.println("Delivery Method: " + deliveryMethod);

        System.out.println("==========================================");
        System.out.println("     THANK YOU FOR SHOPPING WITH US!");
        System.out.println("==========================================");
    }
}
