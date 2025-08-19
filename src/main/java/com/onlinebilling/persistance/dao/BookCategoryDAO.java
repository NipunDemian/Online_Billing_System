package com.onlinebilling.persistance.dao;

import com.onlinebilling.business.bookcategory.model.BookCategory;
import com.onlinebilling.exception.DataAccessException;
import com.onlinebilling.exception.ValidationException;
import com.onlinebilling.persistance.util.DBConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookCategoryDAO {
    private static BookCategoryDAO instance;
    private BookCategoryDAO() {}
    public static synchronized BookCategoryDAO getInstance() {
        if (instance == null) instance = new BookCategoryDAO();
        return instance;
    }

    public List<BookCategory> getAllCategories() {
        List<BookCategory> list = new ArrayList<>();
        // Using camelCase table name as per project convention
        String sql = "SELECT id, name FROM bookCategory ORDER BY name";
        try (Connection conn = DBConnectionManager.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                BookCategory bc = new BookCategory();
                bc.setId(rs.getInt("id"));
                bc.setName(rs.getString("name"));
                list.add(bc);
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error fetching book categories", e);
        }
        return list;
    }

    public void addCategory(String name, String createdBy) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Category name cannot be empty");
        }
        if (createdBy == null || createdBy.trim().isEmpty()) {
            throw new IllegalArgumentException("CreatedBy is required");
        }
        String checkSql = "SELECT 1 FROM bookCategory WHERE LOWER(name) = LOWER(?)";
        String insertSql = "INSERT INTO bookCategory (name, CreatedBy, CreatedDate) VALUES (?, ?, ?)";
        try (Connection conn = DBConnectionManager.getInstance().getConnection()) {
            try (PreparedStatement chk = conn.prepareStatement(checkSql)) {
                chk.setString(1, name.trim());
                try (ResultSet rs = chk.executeQuery()) {
                    if (rs.next()) {
                        throw new ValidationException("Duplicate category name", "A category with this name already exists.");
                    }
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
                ps.setString(1, name.trim());
                ps.setString(2, createdBy.trim());
                ps.setTimestamp(3, new java.sql.Timestamp(System.currentTimeMillis()));
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error accessing data: Error adding book category", e);
        }
    }

    public void updateCategory(int id, String name) {
        if (id <= 0) {
            throw new IllegalArgumentException("Invalid category id");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Category name cannot be empty");
        }

        String duplicateCheckSql = "SELECT 1 FROM bookCategory WHERE LOWER(name) = LOWER(?) AND id <> ?";
        String updateSql = "UPDATE bookCategory SET name = ? WHERE id = ?";
        try (Connection conn = DBConnectionManager.getInstance().getConnection()) {
            // Check duplicate by name excluding current id
            try (PreparedStatement chk = conn.prepareStatement(duplicateCheckSql)) {
                chk.setString(1, name.trim());
                chk.setInt(2, id);
                try (ResultSet rs = chk.executeQuery()) {
                    if (rs.next()) {
                        throw new ValidationException("Duplicated category name", "A category with this name already exists.");
                    }
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(updateSql)) {
                ps.setString(1, name.trim());
                ps.setInt(2, id);
                int updated = ps.executeUpdate();
                if (updated == 0) {
                    throw new DataAccessException("No category found to update with id: " + id);
                }
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error updating book category", e);
        }
    }

    public void deleteCategory(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Invalid category id");
        }

        String deleteSql = "DELETE FROM bookCategory WHERE id = ?";
        try (Connection conn = DBConnectionManager.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(deleteSql)) {
            ps.setInt(1, id);
            int deleted = ps.executeUpdate();
            if (deleted == 0) {
                throw new DataAccessException("No category found to delete with id: " + id);
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error deleting book category", e);
        }
    }
}
