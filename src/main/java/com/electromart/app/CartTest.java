
package com.electromart.app;

import com.electromart.cart.ShoppingCart;
import com.electromart.model.product.Phone;
import com.electromart.model.product.Laptop;

public class CartTest {

    public static void main(String[] args) {

        // Create sample products
        Phone phone = new Phone(
                1,
                "Samsung Galaxy A55",
                "Samsung smartphone",
                45000,
                10,
                0.2,
                "Samsung",
                "Galaxy A55",
                "256GB"
        );

        Laptop laptop = new Laptop(
                2,
                "HP EliteBook",
                "Business laptop",
                85000,
                25,
                1.5,
                "HP",
                "Intel Core i5",
                "16GB",
                "512GB SSD"
        );

        // Create a shopping cart
        ShoppingCart cart = new ShoppingCart(1, 101);

        // Add products
        cart.addProduct(phone, 2);
        cart.addProduct(laptop, 1);

        // Display cart
        cart.displayCart();

        // Update phone quantity
        cart.updateQuantity(1, 3);

        // Display updated cart
        System.out.println("\nAFTER QUANTITY UPDATE:");
        cart.displayCart();

        // Remove laptop
        cart.removeProduct(2);

        // Display final cart
        System.out.println("\nAFTER REMOVING LAPTOP:");
        cart.displayCart();

        // Display final total
        System.out.println("\nFinal Total: KES " + cart.calculateTotal());
        System.out.println("You are always welcomed to DracoElectronics");
    }
}
