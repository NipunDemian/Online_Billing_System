package com.onlinebilling.persistance.dao;

import com.onlinebilling.business.customer.model.Customer;
import com.onlinebilling.exception.DataAccessException;
import com.onlinebilling.exception.ValidationException;
import com.onlinebilling.persistance.util.DBConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

    private static CustomerDAO instance;

    private CustomerDAO() {}

    public static CustomerDAO getInstance() {
        if (instance == null) {
            synchronized (CustomerDAO.class) {
                if (instance == null) {
                    instance = new CustomerDAO();
                }
            }
        }
        return instance;
    }

    /**
     * Updates an existing customer (by account_number). Performs uniqueness checks for telephone and email
     * excluding the same account.
     *
     * @param customer the customer with updated fields; must include accountNumber
     */
    public void updateCustomer(Customer customer) {
        if (customer == null || customer.getAccountNumber() == null || customer.getAccountNumber().trim().isEmpty()) {
            throw new IllegalArgumentException("Customer and account number are required for update");
        }

        String accNo = customer.getAccountNumber();

        String checkTelSql = "SELECT 1 FROM customers WHERE telephone = ? AND account_number <> ? AND (IsDeleted = 0 OR IsDeleted IS NULL)";
        String checkEmailSql = "SELECT 1 FROM customers WHERE email = ? AND account_number <> ? AND (IsDeleted = 0 OR IsDeleted IS NULL)";
        String sql = "UPDATE customers SET name = ?, address = ?, telephone = ?, email = ?, units_consumed = ? WHERE account_number = ? AND (IsDeleted = 0 OR IsDeleted IS NULL)";

        try (Connection connection = DBConnectionManager.getInstance().getConnection()) {
            // Uniqueness check: telephone
            try (PreparedStatement checkTel = connection.prepareStatement(checkTelSql)) {
                checkTel.setString(1, customer.getTelephone());
                checkTel.setString(2, accNo);
                try (ResultSet rs = checkTel.executeQuery()) {
                    if (rs.next()) {
                        throw new ValidationException("Duplicate telephone", "Another customer already uses this contact number.");
                    }
                }
            }

            // Uniqueness check: email
            try (PreparedStatement checkEmail = connection.prepareStatement(checkEmailSql)) {
                checkEmail.setString(1, customer.getEmail());
                checkEmail.setString(2, accNo);
                try (ResultSet rs = checkEmail.executeQuery()) {
                    if (rs.next()) {
                        throw new ValidationException("Duplicate email", "Another customer already uses this email address.");
                    }
                }
            }

            // Perform update
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setString(1, customer.getName());
                ps.setString(2, customer.getAddress());
                ps.setString(3, customer.getTelephone());
                ps.setString(4, customer.getEmail());
                ps.setInt(5, customer.getUnitsConsumed());
                ps.setString(6, accNo);

                int affected = ps.executeUpdate();
                if (affected == 0) {
                    throw new DataAccessException("Updating customer failed or customer not found.");
                }
            }
        } catch (SQLException e) {
            // DB-enforced uniqueness fallback
            if ("23000".equals(e.getSQLState()) && e.getMessage() != null && e.getMessage().contains("Duplicate entry")) {
                String msg = e.getMessage();
                if (msg.contains("telephone")) {
                    throw new ValidationException("Duplicate telephone", "Another customer already uses this contact number.");
                } else if (msg.contains("email")) {
                    throw new ValidationException("Duplicate email", "Another customer already uses this email address.");
                }
                throw new ValidationException("Duplicate value", "Duplicate value for a unique field.");
            }
            throw new DataAccessException("Error updating customer in database", e);
        }
    }

    /**
     * Find a customer by telephone or email (case-insensitive for email).
     * Returns the first match if multiple exist.
     */
    public Customer findByPhoneOrEmail(String query) {
        if (query == null || query.trim().isEmpty()) {
            throw new IllegalArgumentException("Search query cannot be null or empty");
        }
        String sql = "SELECT * FROM customers WHERE (IsDeleted = 0 OR IsDeleted IS NULL) AND (telephone = ? OR LOWER(email) = LOWER(?)) LIMIT 1";
        try (Connection conn = DBConnectionManager.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, query.trim());
            ps.setString(2, query.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Customer customer = new Customer();
                    customer.setAccountNumber(rs.getString("account_number"));
                    customer.setName(rs.getString("name"));
                    customer.setAddress(rs.getString("address"));
                    customer.setTelephone(rs.getString("telephone"));
                    try { customer.setEmail(rs.getString("email")); } catch (SQLException ignore) {}
                    customer.setUnitsConsumed(rs.getInt("units_consumed"));
                    return customer;
                }
            }
            return null;
        } catch (SQLException e) {
            throw new DataAccessException("Error searching customer by phone/email: " + query, e);
        }
    }

    /**
     * Adds a new customer to the database.
     *
     * @param customer the customer to add
     * @throws DataAccessException if there is an error accessing the database
     * @throws IllegalArgumentException if the customer is null or has invalid data
     */
    public void addCustomer(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }

        // account_number is now an AUTO INCREMENT column managed by the DB.
        // Do NOT insert a value for account_number; let the DB generate it.
        // Insert units_consumed explicitly to avoid relying on DB defaults
        // Also persist audit fields CreatedBy and CreatedDate
        String sql = "INSERT INTO customers (name, address, telephone, email, units_consumed, CreatedBy, CreatedDate) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnectionManager.getInstance().getConnection()) {
            // Pre-check for duplicate telephone
            String checkTelSql = "SELECT 1 FROM customers WHERE telephone = ?";
            try (PreparedStatement checkTel = connection.prepareStatement(checkTelSql)) {
                checkTel.setString(1, customer.getTelephone());
                try (ResultSet rs = checkTel.executeQuery()) {
                    if (rs.next()) {
                        throw new ValidationException(
                                "Duplicate telephone",
                                "A customer with this contact number already exists.");
                    }
                }
            }

            // Pre-check for duplicate email
            String checkEmailSql = "SELECT 1 FROM customers WHERE email = ?";
            try (PreparedStatement checkEmail = connection.prepareStatement(checkEmailSql)) {
                checkEmail.setString(1, customer.getEmail());
                try (ResultSet rs = checkEmail.executeQuery()) {
                    if (rs.next()) {
                        throw new ValidationException(
                                "Duplicate email",
                                "A customer with this email already exists.");
                    }
                }
            }

            // Insert customer without specifying account_number; retrieve generated key
            try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, customer.getName());
                ps.setString(2, customer.getAddress());
                ps.setString(3, customer.getTelephone());
                ps.setString(4, customer.getEmail());
                // For new customers, unitsConsumed will be 0 unless set elsewhere
                ps.setInt(5, customer.getUnitsConsumed());
                ps.setString(6, customer.getCreatedBy());
                Timestamp createdTs = customer.getCreatedDate() != null ? customer.getCreatedDate() : new Timestamp(System.currentTimeMillis());
                ps.setTimestamp(7, createdTs);

                int affectedRows = ps.executeUpdate();

                if (affectedRows == 0) {
                    throw new DataAccessException("Creating customer failed, no rows affected.");
                }

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        // Store generated account_number back into the object as String for compatibility
                        customer.setAccountNumber(String.valueOf(rs.getInt(1)));
                    }
                }
            }

        } catch (SQLException e) {
            // Handle race conditions or DB-enforced uniqueness
            if ("23000".equals(e.getSQLState()) && e.getMessage() != null && e.getMessage().contains("Duplicate entry")) {
                String msg = e.getMessage();
                if (msg.contains("telephone")) {
                    throw new ValidationException("Duplicate telephone", "A customer with this contact number already exists.");
                } else if (msg.contains("email")) {
                    throw new ValidationException("Duplicate email", "A customer with this email already exists.");
                }
                // Fallback
                throw new ValidationException("Duplicate value", "Duplicate value for a unique field.");
            }
            throw new DataAccessException("Error adding customer to database", e);
        }
    }


    /**
     * Retrieves all customers from the database.
     *
     * @return a list of all customers
     * @throws DataAccessException if there is an error accessing the database
     */
    public List<Customer> getAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM customers WHERE (IsDeleted = 0 OR IsDeleted IS NULL)";

        try (Connection conn = DBConnectionManager.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Customer customer = new Customer();
                customer.setAccountNumber(rs.getString("account_number"));
                customer.setName(rs.getString("name"));
                customer.setAddress(rs.getString("address"));
                customer.setTelephone(rs.getString("telephone"));
                try { customer.setEmail(rs.getString("email")); } catch (SQLException ignore) {}
                customer.setUnitsConsumed(rs.getInt("units_consumed"));
                customers.add(customer);
            }

        } catch (SQLException e) {
            throw new DataAccessException("Error retrieving customers from database", e);
        }
        
        return customers;
    }
    
    /**
     * Finds a customer by their account number.
     *
     * @param accountNumber the account number to search for
     * @return the customer if found, null otherwise
     * @throws DataAccessException if there is an error accessing the database
     * @throws IllegalArgumentException if the account number is null or empty
     */
    public Customer findCustomerByAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be null or empty");
        }
        
        String sql = "SELECT * FROM customers WHERE account_number = ? AND (IsDeleted = 0 OR IsDeleted IS NULL)";
        
        try (Connection conn = DBConnectionManager.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, accountNumber);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Customer customer = new Customer();
                    customer.setAccountNumber(rs.getString("account_number"));
                    customer.setName(rs.getString("name"));
                    customer.setAddress(rs.getString("address"));
                    customer.setTelephone(rs.getString("telephone"));
                    try { customer.setEmail(rs.getString("email")); } catch (SQLException ignore) {}
                    customer.setUnitsConsumed(rs.getInt("units_consumed"));
                    return customer;
                }
            }
            
            return null;
            
        } catch (SQLException e) {
            throw new DataAccessException("Error finding customer with account number: " + accountNumber, e);
        }
    }

    /**
     * Soft delete a customer by setting IsDeleted=1 and updating audit fields.
     *
     * @param accountNumber the account number to delete
     * @param deletedBy username performing the deletion
     */
    public void softDeleteCustomer(String accountNumber, String deletedBy) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be null or empty");
        }

        String sql = "UPDATE customers SET IsDeleted = 1, DeletedBy = ?, DeletedDate = ? WHERE account_number = ? AND (IsDeleted = 0 OR IsDeleted IS NULL)";

        try (Connection conn = DBConnectionManager.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, deletedBy);
            ps.setTimestamp(2, new Timestamp(System.currentTimeMillis()));
            ps.setString(3, accountNumber);

            int affected = ps.executeUpdate();
            if (affected == 0) {
                // Either already deleted or not found; you may choose to ignore or throw.
                // We'll ignore to keep idempotent behavior.
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error soft deleting customer with account number: " + accountNumber, e);
        }
    }
}
