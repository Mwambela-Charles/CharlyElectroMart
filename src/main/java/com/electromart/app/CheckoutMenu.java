
package com.electromart.app;

import com.electromart.model.Customer;
import com.electromart.order.Order;
import com.electromart.order.OrderStatus;
import com.electromart.payment.Payment;
import com.electromart.delivery.Delivery;
import com.electromart.receipt.Receipt;
import com.electromart.service.CartService;
import com.electromart.service.CheckoutService;
import com.electromart.service.ReceiptService;
import com.electromart.repository.CartRetrievalRepository;
import com.electromart.util.InputHelper;

import java.math.BigDecimal;
import java.sql.SQLException;

public class CheckoutMenu {

    private final Customer customer;
    private final InputHelper input;
    private final CartService cartService = new CartService();


    private final CheckoutService checkoutService;
    private final CartRetrievalRepository cartRepository;
    private final ReceiptService receiptService;

    public CheckoutMenu(Customer customer, InputHelper input) {

        this.customer = customer;
        this.input = input;

        this.checkoutService = new CheckoutService();
        this.cartRepository = new CartRetrievalRepository();
        this.receiptService = new ReceiptService();
    }

    public void startCheckout() {

        try {
            Integer cartId =
                    cartRepository.findCartIdByCustomer(
                            customer.getUserId()
                    );

            if (cartId == null) {
                System.out.println("You do not have a shopping cart.");
                return;
            }

            BigDecimal subtotal =
                    checkoutService.calculateCartSubtotal(cartId);

            if (subtotal.compareTo(BigDecimal.ZERO) <= 0) {
                System.out.println("Your shopping cart is empty.");
                return;
            }

            System.out.println("\n========== CHECKOUT ==========");
            System.out.println("Customer: " + customer.getFullName());
            System.out.println("Subtotal: KES " + subtotal);
            System.out.println("Discount: KES 0.00");
            System.out.println("Total: KES " + subtotal);

            System.out.println("\n1. Confirm Order");
            System.out.println("2. Cancel Checkout");

            int choice = input.readInt("Choose an option: ");

            if (choice != 1) {
                System.out.println("Checkout cancelled.");
                return;
            }

            // STEP 1: Create the order
            int orderId = checkoutService.createOrder(
                    customer.getUserId(),
                    cartId
            );

            System.out.println("\nOrder created successfully!");
            System.out.println("Order ID: " + orderId);

            // STEP 2: Process payment
            System.out.println("\n========== PAYMENT ==========");

            PaymentMenu paymentMenu = new PaymentMenu(input);

            Payment payment = paymentMenu.processPayment(
                    orderId,
                    subtotal
            );

            if (payment == null) {

                checkoutService.cancelPendingOrderAndRestoreStock(orderId);

                System.out.println(
                        "Payment was not completed."
                );

                System.out.println(
                        "Your order has been cancelled."
                );

                System.out.println(
                        "Reserved product stock has been restored."
                );

                return;
            }

            // Update order after successful payment
            checkoutService.updateOrderStatus(
                    orderId,
                    OrderStatus.CONFIRMED
            );

            // STEP 3: Select delivery
            System.out.println("\n========== DELIVERY ==========");

            DeliveryMenu deliveryMenu = new DeliveryMenu(input);

            Delivery delivery =
                    deliveryMenu.processDelivery(orderId);

            if (delivery == null) {
                System.out.println(
                        "Delivery was not completed. "
                                + "Please contact the administrator."
                );
                return;
            }

            // STEP 4: Retrieve complete order details
            Order order = checkoutService.getOrderForReceipt(
                    orderId,
                    customer.getUserId()
            );

            // STEP 5: Generate receipt
            Receipt receipt = receiptService.createReceipt(
                    order,
                    payment.getPaymentMethod(),
                    payment.getTransactionReference(),
                    delivery.getDeliveryMethod()
            );

            System.out.println("\nGenerating your receipt...");


            receipt.generateReceipt();
            // Clear the cart after successful checkout
            cartService.clearCart(cartId);

            System.out.println(
                    "Thank you! Your order has been completed successfully."
            );
        } catch (SQLException e) {

            System.out.println("\nCheckout failed.");
            System.out.println("Database error: " + e.getMessage());

        } catch (Exception e) {

            System.out.println("\nAn error occurred during checkout.");
            System.out.println("Error: " + e.getMessage());
        }

    }
}
