
package com.electromart.app;

import com.electromart.model.Customer;
import com.electromart.service.ProductService;
import com.electromart.service.CartService;
import com.electromart.repository.CartRetrievalRepository;
import com.electromart.util.InputHelper;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class CustomerMenu {

    private final Customer customer;
    private final InputHelper input;

    private final ProductService productService;
    private final CartService cartService;
    private final CartRetrievalRepository cartRepository;

    private int cartId;

    public CustomerMenu(Customer customer, InputHelper input) {
        this.customer = customer;
        this.input = input;

        this.productService = new ProductService();
        this.cartService = new CartService();
        this.cartRepository = new CartRetrievalRepository();
    }

    public void showMenu() {

        try {
            Integer existingCartId =
                    cartRepository.findCartIdByCustomer(customer.getUserId());

            if (existingCartId == null) {
                cartId = cartService.createCart(customer.getUserId());
            } else {
                cartId = existingCartId;
            }

        } catch (SQLException e) {
            System.out.println("Unable to access your shopping cart.");
            System.out.println("Error: " + e.getMessage());
            return;
        }

        boolean running = true;

        while (running) {

            System.out.println("\n================================");
            System.out.println("       ELECTROMART CUSTOMER");
            System.out.println("================================");
            System.out.println("Welcome, " + customer.getFullName());
            System.out.println("1. View Products");
            System.out.println("2. Add Product to Cart");
            System.out.println("3. View Shopping Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Logout");
            System.out.println("================================");

            int choice = input.readInt("Choose an option: ");

            switch (choice) {

                case 1:
                    viewProducts();
                    break;

                case 2:
                    addProductToCart();
                    break;

                case 3:
                    viewCart();
                    break;

                case 4:
                    CheckoutMenu checkoutMenu =
                            new CheckoutMenu(customer, input);

                    checkoutMenu.startCheckout();
                    break;

                case 5:
                    System.out.println("You have successfully logged out.");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void viewProducts() {

        System.out.println("\n========== AVAILABLE PRODUCTS ==========");

        try {
            productService.displayAllProducts();
        } catch (SQLException e) {
            System.out.println("Unable to retrieve products.");
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void addProductToCart() {

        try {
            List<Map<String, Object>> products =
                    productService.getAllProducts();

            if (products.isEmpty()) {
                System.out.println("No products are currently available.");
                return;
            }

            System.out.println("\n========== AVAILABLE PRODUCTS ==========");

            for (Map<String, Object> product : products) {
                System.out.println(
                        "ID: " + product.get("productId")
                                + " | Name: " + product.get("productName")
                                + " | Price: KES " + product.get("price")
                                + " | Stock: " + product.get("stockQuantity")
                );
            }

            int productId = input.readInt("\nEnter Product ID: ");
            int quantity = input.readInt("Enter Quantity: ");

            if (quantity <= 0) {
                System.out.println("Quantity must be greater than zero.");
                return;
            }

            Map<String, Object> selectedProduct = null;

            for (Map<String, Object> product : products) {

                Number id = (Number) product.get("productId");

                if (id.intValue() == productId) {
                    selectedProduct = product;
                    break;
                }
            }

            if (selectedProduct == null) {
                System.out.println("Product not found.");
                return;
            }

            Number stock =
                    (Number) selectedProduct.get("stockQuantity");

            if (stock.intValue() < quantity) {
                System.out.println("Insufficient stock available.");
                return;
            }

            Object priceValue = selectedProduct.get("price");

            BigDecimal price;

            if (priceValue instanceof BigDecimal) {
                price = (BigDecimal) priceValue;
            } else {
                price = new BigDecimal(priceValue.toString());
            }

            cartService.addProductToCart(
                    cartId,
                    productId,
                    quantity,
                    price.doubleValue()
            );

            System.out.println("Product successfully added to your cart.");

        } catch (SQLException e) {
            System.out.println("Unable to add product to cart.");
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewCart() {

        System.out.println("\n========== YOUR SHOPPING CART ==========");

        try {
            cartService.displayCart(cartId);

        } catch (SQLException e) {
            System.out.println("Unable to display your shopping cart.");
            System.out.println("Error: " + e.getMessage());
        }
    }
}
/*
- Finds the customer's existing shopping cart or creates one.
- Displays products retrieved from MySQL.
- Allows customers to add products by ID and quantity.
- Checks available stock before adding products.
- Displays the customer's shopping cart.
- Allows customers to log out.
It connects the customer-facing menu to the service and repository layers we have already created.
 */
