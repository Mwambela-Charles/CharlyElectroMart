
package com.electromart.app;

import com.electromart.model.Administrator;
import com.electromart.model.product.Product;
import com.electromart.model.product.PhysicalProduct;
import com.electromart.service.ProductService;
import com.electromart.util.InputHelper;
import com.electromart.util.AdminProductFactory;

import java.sql.SQLException;
//It provides the administrator with options to view the inventory and add products to the MySQL database.
public class AdminMenu {

    private final Administrator administrator;
    private final InputHelper input;

    private final ProductService productService;
    private final AdminProductFactory productFactory;

    public AdminMenu(Administrator administrator, InputHelper input) {
        this.administrator = administrator;
        this.input = input;

        this.productService = new ProductService();
        this.productFactory = new AdminProductFactory();
    }

    public void showMenu() {

        boolean running = true;

        while (running) {

            System.out.println("\n================================");
            System.out.println("       ELECTROMART ADMIN");
            System.out.println("================================");
            System.out.println("Welcome, " + administrator.getFullName());
            System.out.println("1. View All Products");
            System.out.println("2. Add New Product");
            System.out.println("3. Logout");
            System.out.println("================================");

            int choice = input.readInt("Choose an option: ");

            switch (choice) {

                case 1:
                    viewProducts();
                    break;

                case 2:
                    addProduct();
                    break;

                case 3:
                    System.out.println("Administrator logged out.");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private void viewProducts() {

        System.out.println("\n========== PRODUCT INVENTORY ==========");

        try {
            productService.displayAllProducts();

        } catch (SQLException e) {
            System.out.println("Unable to retrieve products.");
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void addProduct() {

        System.out.println("\n========== ADD NEW PRODUCT ==========");
        System.out.println("1. Phone");
        System.out.println("2. Laptop");
        System.out.println("3. Computer Accessory");
        System.out.println("4. Electronic Component");
        System.out.println("5. Digital Product");
        System.out.println("6. Subscription Product");

        int choice = input.readInt("Select product category: ");

        if (choice < 1 || choice > 6) {
            System.out.println("Invalid product category.");
            return;
        }

        try {
            Product product = productFactory.createProduct(choice, input);

            String category;
            String productType;
            int stockQuantity;

            switch (choice) {

                case 1:
                    category = "Phones";
                    productType = "PHYSICAL";
                    break;

                case 2:
                    category = "Laptops";
                    productType = "PHYSICAL";
                    break;

                case 3:
                    category = "Computer Accessories";
                    productType = "PHYSICAL";
                    break;

                case 4:
                    category = "Electronic Components";
                    productType = "PHYSICAL";
                    break;

                case 5:
                    category = "Digital Products";
                    productType = "DIGITAL";
                    break;

                case 6:
                    category = "Subscriptions";
                    productType = "SUBSCRIPTION";
                    break;

                default:
                    return;
            }

            if (product instanceof PhysicalProduct) {
                stockQuantity =
                        ((PhysicalProduct) product).getStockQuantity();
            } else {
                stockQuantity = 0;
            }

            productService.addProduct(
                    product,
                    category,
                    stockQuantity,
                    productType
            );

            System.out.println("Product added successfully!");

        } catch (SQLException e) {
            System.out.println("Unable to save product to the database.");
            System.out.println("Error: " + e.getMessage());

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid product information: "
                    + e.getMessage());
        }
    }
}
