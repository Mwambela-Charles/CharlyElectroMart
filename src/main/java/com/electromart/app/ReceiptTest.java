
package com.electromart.app;

import com.electromart.order.Order;
import com.electromart.order.OrderItem;
import com.electromart.order.OrderStatus;
import com.electromart.model.product.Phone;
import com.electromart.model.product.Laptop;
import com.electromart.receipt.Receipt;

public class ReceiptTest {

    public static void main(String[] args) {

        // Create sample products
        Phone phone = new Phone(
                1, "Samsung Galaxy A55",
                "Samsung smartphone",
                45000, 10, 0.2,
                "Samsung", "Galaxy A55", "256GB"
        );

        Laptop laptop = new Laptop(
                2, "HP EliteBook",
                "Business laptop",
                85000, 5, 1.5,
                "HP", "Intel Core i5", "16GB", "512GB SSD"
        );

        // Create an order
        Order order = new Order(1001, 101);

        order.addOrderItem(new OrderItem(phone, 2));
        order.addOrderItem(new OrderItem(laptop, 1));

        order.setDiscountAmount(5000);
        order.setOrderStatus(OrderStatus.CONFIRMED);

        // Generate receipt
        Receipt receipt = new Receipt(
                order,
                "M-Pesa",
                "MPESA-TEST123",
                "Physical Delivery"
        );

        receipt.generateReceipt();
    }
}
