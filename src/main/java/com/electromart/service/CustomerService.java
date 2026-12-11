
package com.electromart.service;

import com.electromart.model.Customer;
import com.electromart.repository.CustomerRepository;

import java.sql.SQLException;
import java.util.List;

public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService() {
        this.customerRepository = new CustomerRepository();
    }

    public Customer getCustomerById(int customerId)
            throws SQLException {

        if (customerId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid customer ID.");
        }

        return customerRepository.findCustomerById(customerId);
    }

    public List<Customer> getAllCustomers()
            throws SQLException {

        return customerRepository.getAllCustomers();
    }

    public void displayAllCustomers() throws SQLException {

        List<Customer> customers = getAllCustomers();

        if (customers.isEmpty()) {
            System.out.println("No registered customers found.");
            return;
        }

        System.out.println("\n========== ELECTROMART CUSTOMERS ==========");

        for (Customer customer : customers) {

            System.out.println("-------------------------------------------");
            System.out.println("Customer ID: " + customer.getUserId());
            System.out.println("Name: " + customer.getFullName());
            System.out.println("Email: " + customer.getEmail());
            System.out.println("Phone: " + customer.getPhoneNumber());
        }

        System.out.println("-------------------------------------------");
    }
}
