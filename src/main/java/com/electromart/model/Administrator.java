

package com.electromart.model;

public class Administrator extends User {

    public Administrator(int userId, String fullName,
                         String email, String password,
                         String phoneNumber) {

        super(userId, fullName, email, password, phoneNumber);
    }

    @Override
    public void displayDashboard() {

        System.out.println("\n===== ADMINISTRATOR DASHBOARD =====");
        System.out.println("Welcome, " + getFullName());
        System.out.println("1. Add Products");
        System.out.println("2. Update Products");
        System.out.println("3. Remove Products");
        System.out.println("4. View All Orders");
        System.out.println("5. Manage Deliveries");
        System.out.println("6. Logout");
    }
}
