
package com.electromart.app;

import com.electromart.model.User;
import com.electromart.model.Customer;
import com.electromart.model.Administrator;

import com.electromart.service.AuthenticationService;
import com.electromart.service.RegistrationService;

import com.electromart.util.InputHelper;

public class Main {

    public static void main(String[] args) {

        InputHelper input = new InputHelper();

        AuthenticationService authenticationService =
                new AuthenticationService();

        RegistrationService registrationService =
                new RegistrationService();

        boolean running = true;

        while (running) {

            System.out.println("\n=======  ======   1===========");
            System.out.println("       WELCOME TO ELECTROMART");
            System.out.println("============        ===========");
            System.out.println("1. Customer Registration");
            System.out.println("2. Login");
            System.out.println("3. Administrator Setup");
            System.out.println("4. Exit");
            System.out.println("================================");

            int choice = input.readInt("Select an option: ");

            switch (choice) {

                case 1:
                    registerCustomer(input, registrationService);
                    break;

                case 2:
                    login(input, authenticationService);
                    break;

                case 3:
                    AdminSetupMenu setupMenu =
                            new AdminSetupMenu(input);

                    setupMenu.createAdministrator();
                    break;

                case 4:
                    System.out.println(
                            "Thank you for visiting ElectroMart!"
                    );
                    running = false;
                    break;

                default:
                    System.out.println("Invalid selection.");
            }
        }
    }

    private static void registerCustomer(
            InputHelper input,
            RegistrationService registrationService
    ) {

        System.out.println("\n========== CUSTOMER REGISTRATION ==========");

        String name = input.readNonEmptyString("Full name: ");
        String email = input.readNonEmptyString("Email: ");
        String password = input.readPassword("Password: ");
        String phone = input.readNonEmptyString(
                "Phone number (e.g. +254712345678): "
        );

        try {
            int customerId = registrationService.registerCustomer(
                    name, email, password, phone
            );

            System.out.println("Registration successful!");
            System.out.println("Your Customer ID is: " + customerId);

        } catch (IllegalArgumentException e) {
            System.out.println("Registration error: " + e.getMessage());

        } catch (java.sql.SQLException e) {
            System.out.println("Database registration failed.");
            System.out.println("Details: " + e.getMessage());
        }
    }

    private static void login(
            InputHelper input,
            AuthenticationService authenticationService
    ) {

        System.out.println("\n          ELECTROMART LOGIN   =");

        String email = input.readNonEmptyString("Email: ");
        String password = input.readPassword("Password: ");

        try {
            User user = authenticationService.login(email, password);

            if (user == null) {
                System.out.println("Invalid email or password.");
                return;
            }

            System.out.println(
                    "Welcome, " + user.getFullName() + "!"
            );

            if (user instanceof Administrator) {

                AdminMenu adminMenu = new AdminMenu(
                        (Administrator) user,
                        input
                );

                adminMenu.showMenu();

            } else if (user instanceof Customer) {

                CustomerMenu customerMenu = new CustomerMenu(
                        (Customer) user,
                        input
                );

                customerMenu.showMenu();
            }

        } catch (java.sql.SQLException e) {
            System.out.println("Login failed due to a database error.");
            System.out.println("Details: " + e.getMessage());
        }
    }
}
