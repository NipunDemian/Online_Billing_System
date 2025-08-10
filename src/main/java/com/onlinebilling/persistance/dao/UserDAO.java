package com.onlinebilling.persistance.dao;

import com.onlinebilling.business.User.model.User;
import com.onlinebilling.exception.DataAccessException;
import com.onlinebilling.persistance.util.DBConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Data Access Object for user-related database operations.
 */

public class UserDAO {
    private static UserDAO instance;

    private UserDAO() {}

    /**
     * Returns the singleton instance of UserDAO.
     *
     * @return the singleton instance
     */
    public static synchronized UserDAO getInstance() {
        if (instance == null) {
            instance = new UserDAO();
        }
        return instance;
    }

    /**
     * Authenticates a user with the given username and password.
     *
     * @param username the username
     * @param password the password (should be hashed)
     * @return the authenticated user, or null if authentication fails
     * @throws IllegalArgumentException if username or password is null or empty
     * @throws DataAccessException if there is an error accessing the database
     */
    public User authenticate(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be null or empty");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }

        // Adjusted to match schema without 'is_active' column
        String sql = "SELECT id, username, password, role FROM users WHERE username = ? AND password = ? AND (IsDeleted = 0 OR IsDeleted IS NULL)";

        try (Connection conn = DBConnectionManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username.trim());
            stmt.setString(2, password.trim());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getInt("id"),
                            rs.getString("username"),
                            null, // Don't expose the password hash
                            rs.getString("role")
                    );
                }
                return null; // Authentication failed
            }

        } catch (SQLException e) {
            throw new DataAccessException("Error authenticating user: " + username, e);
        }
    }
    
    /**
     * Finds a user by their username.
     *
     * @param username the username to search for
     * @return the user if found, null otherwise
     * @throws IllegalArgumentException if username is null or empty
     * @throws DataAccessException if there is an error accessing the database
     */
    public User findByUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be null or empty");
        }

        // Adjusted to match schema without 'is_active' column
        String sql = "SELECT id, username, role FROM users WHERE username = ?";

        try (Connection conn = DBConnectionManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username.trim());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getInt("id"),
                            rs.getString("username"),
                            null, // Don't expose the password hash
                            rs.getString("role")
                    );
                }
                return null; // User not found
            }

        } catch (SQLException e) {
            throw new DataAccessException("Error finding user: " + username, e);
        }
    }

    /**
     * Creates a new user.
     */
    public void addUser(User user) {
        if (user == null) throw new IllegalArgumentException("User cannot be null");

        String dupSql = "SELECT 1 FROM users WHERE username = ? AND (IsDeleted = 0 OR IsDeleted IS NULL)";
        String sql = "INSERT INTO users (username, password, role, CreatedBy, CreatedDate) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnectionManager.getInstance().getConnection()) {
            try (PreparedStatement chk = conn.prepareStatement(dupSql)) {
                chk.setString(1, user.getUsername());
                try (ResultSet rs = chk.executeQuery()) {
                    if (rs.next()) {
                        throw new DataAccessException("Username already exists");
                    }
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, user.getUsername());
                ps.setString(2, user.getPassword());
                ps.setString(3, user.getRole());
                ps.setString(4, user.getCreatedBy());
                ps.setTimestamp(5, user.getCreatedDate() != null ? user.getCreatedDate() : new Timestamp(System.currentTimeMillis()));
                int affected = ps.executeUpdate();
                if (affected == 0) {
                    throw new DataAccessException("Creating user failed, no rows affected.");
                }
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error creating user", e);
        }
    }

    /**
     * Returns all non-deleted users.
     */
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT id, username, role, CreatedBy, CreatedDate FROM users WHERE (IsDeleted = 0 OR IsDeleted IS NULL)";

        try (Connection conn = DBConnectionManager.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setRole(rs.getString("role"));
                try { u.setCreatedBy(rs.getString("CreatedBy")); } catch (SQLException ignore) {}
                try { u.setCreatedDate(rs.getTimestamp("CreatedDate")); } catch (SQLException ignore) {}
                users.add(u);
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error fetching users", e);
        }
        return users;
    }

    /**
     * Soft delete a user by username.
     */
    public void softDeleteUser(String username, String deletedBy) {
        if (username == null || username.trim().isEmpty()) throw new IllegalArgumentException("Username cannot be empty");
        String sql = "UPDATE users SET IsDeleted = 1, DeletedBy = ?, DeletedDate = ? WHERE username = ? AND (IsDeleted = 0 OR IsDeleted IS NULL)";

        try (Connection conn = DBConnectionManager.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, deletedBy);
            ps.setTimestamp(2, new Timestamp(System.currentTimeMillis()));
            ps.setString(3, username);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("Error soft deleting user", e);
        }
    }
}
