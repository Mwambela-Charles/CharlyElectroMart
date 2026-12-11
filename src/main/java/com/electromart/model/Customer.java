
package com.electromart.model;
//Customer class extends the user class thus inheriting the  attributes and methods

public class Customer extends User {

    public Customer(int userId, String fullName,
                    String email, String password,
                    String phoneNumber) {

        super(userId, fullName, email, password, phoneNumber);//User to call the parentClass constructor
    }

    @Override///the Customer provides its own implementation id the displayDashboad()
    public void displayDashboard() {

        System.out.println("\n===== CUSTOMER DASHBOARD =====");
        System.out.println("Welcome, " + getFullName());
        System.out.println("1. Browse Products");
        System.out.println("2. View Shopping Cart");
        System.out.println("3. Place Order");
        System.out.println("4. View Order History");
        System.out.println("5. Logout");
    }
}

