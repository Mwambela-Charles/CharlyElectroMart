
package com.electromart.service;

import com.electromart.order.Order;
import com.electromart.receipt.Receipt;

public class ReceiptService {

    public Receipt createReceipt(Order order,
                                 String paymentMethod,
                                 String transactionReference,
                                 String deliveryMethod) {

        if (order == null) {
            throw new IllegalArgumentException(
                    "Order cannot be null.");
        }

        if (paymentMethod == null || paymentMethod.isBlank()) {
            throw new IllegalArgumentException(
                    "Payment method is required.");
        }

        if (transactionReference == null
                || transactionReference.isBlank()) {
            throw new IllegalArgumentException(
                    "Transaction reference is required.");
        }

        if (deliveryMethod == null || deliveryMethod.isBlank()) {
            throw new IllegalArgumentException(
                    "Delivery method is required.");
        }

        return new Receipt(
                order,
                paymentMethod,
                transactionReference,
                deliveryMethod
        );
    }
}
