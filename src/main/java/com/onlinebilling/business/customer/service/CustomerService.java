package com.onlinebilling.business.customer.service;

import com.onlinebilling.business.customer.model.Customer;
import com.onlinebilling.persistance.dao.CustomerDAO;

import java.util.List;

public class CustomerService {
    private final CustomerDAO customerDAO;

    public CustomerService() {
        this.customerDAO = CustomerDAO.getInstance();
    }

    public void addCustomer(Customer customer) {
        // Example: Validation before saving
        if (customer.getEmail() == null || customer.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email is required");
        }
        String email = customer.getEmail().trim();
        // Basic email format check
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Invalid email address");
        }
        if (customer.getUnitsConsumed() < 0) {
            throw new IllegalArgumentException("Units consumed cannot be negative");
        }
        if (customer.getTelephone() == null || !customer.getTelephone().matches("\\d{7,15}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }

        customerDAO.addCustomer(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerDAO.getAllCustomers();
    }

    public void updateCustomer(Customer customer) {
        if (customer.getAccountNumber() == null || customer.getAccountNumber().trim().isEmpty()) {
            throw new IllegalArgumentException("Account number is required");
        }
        if (customer.getEmail() == null || customer.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email is required");
        }
        String email = customer.getEmail().trim();
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Invalid email address");
        }
        if (customer.getUnitsConsumed() < 0) {
            throw new IllegalArgumentException("Units consumed cannot be negative");
        }
        if (customer.getTelephone() == null || !customer.getTelephone().matches("\\d{7,15}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }

        customerDAO.updateCustomer(customer);
    }
}