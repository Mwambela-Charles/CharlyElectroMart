
package com.electromart.app;

import com.electromart.service.AdminSetupService;
import com.electromart.util.InputHelper;

import java.sql.SQLException;

public class AdminSetupMenu {

    private final InputHelper input;
    private final AdminSetupService adminSetupService;

    public AdminSetupMenu(InputHelper input) {
        this.input = input;
        this.adminSetupService = new AdminSetupService();
    }

    public void createAdministrator() {

        System.out.println("\n========== ADMINISTRATOR SETUP ==========");

        String name = input.readNonEmptyString("Full name: ");
        String email = input.readNonEmptyString("Email: ");
        String password = input.readPassword("Password: ");

        String phone = input.readNonEmptyString(
                "Phone number (e.g. +254712345678): "
        );

        try {
            int adminId = adminSetupService.createFirstAdministrator(
                    name,
                    email,
                    password,
                    phone
            );

            System.out.println("Administrator created successfully!");
            System.out.println("Administrator ID: " + adminId);

        } catch (IllegalArgumentException |
                 IllegalStateException e) {

            System.out.println("Setup error: " + e.getMessage());

        } catch (SQLException e) {

            System.out.println("Database setup failed.");
            System.out.println("Details: " + e.getMessage());
        }
    }
}
/*
*It provides a console interface for entering the first administrator's details.
*Security note: This is an initial setup mechanism, not a complete production provisioning system. We'll restrict access to it when integrating it into the main application.
 */