package com.onlinebilling.persistance.dao;

import com.onlinebilling.business.inventory.model.Book;
import com.onlinebilling.exception.DataAccessException;
import com.onlinebilling.exception.ValidationException;
import com.onlinebilling.persistance.util.DBConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {
    private static BookDAO instance;
    private BookDAO() {}
    public static synchronized BookDAO getInstance() {
        if (instance == null) instance = new BookDAO();
        return instance;
    }

    public List<Book> getAllBooks() {
        List<Book> list = new ArrayList<>();
        String sql = "SELECT b.id, b.title, b.author, b.category_id, b.quantity, b.unit_cost, b.selling_price FROM books b ORDER BY b.title";
        try (Connection conn = DBConnectionManager.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Book b = new Book();
                b.setId(rs.getInt("id"));
                b.setTitle(rs.getString("title"));
                b.setAuthor(rs.getString("author"));
                b.setCategoryId(rs.getInt("category_id"));
                b.setQuantity(rs.getInt("quantity"));
                try { b.setUnitCost(rs.getDouble("unit_cost")); } catch (SQLException ignore) {}
                try { b.setSellingPrice(rs.getDouble("selling_price")); } catch (SQLException ignore) {}
                list.add(b);
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error fetching books", e);
        }
        return list;
    }

    // Legacy method: defaults prices to 0
    public void addBook(String title, String author, int categoryId, int quantity, String createdBy) {
        addBook(title, author, categoryId, quantity, 0.0, 0.0, createdBy);
    }

    // New method with pricing support
    public void addBook(String title, String author, int categoryId, int quantity, double unitCost, double sellingPrice, String createdBy) {
        if (title == null || title.trim().isEmpty()) throw new IllegalArgumentException("Title is required");
        if (author == null || author.trim().isEmpty()) throw new IllegalArgumentException("Author is required");
        if (categoryId <= 0) throw new IllegalArgumentException("Category is required");
        if (quantity < 0) throw new IllegalArgumentException("Quantity cannot be negative");
        if (unitCost < 0) throw new IllegalArgumentException("Unit cost cannot be negative");
        if (sellingPrice < 0) throw new IllegalArgumentException("Selling price cannot be negative");

        String checkCategory = "SELECT 1 FROM bookCategory WHERE id = ?";
        String insertSql = "INSERT INTO books (title, author, category_id, quantity, unit_cost, selling_price, CreatedBy, CreatedDate) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnectionManager.getInstance().getConnection()) {
            try (PreparedStatement chk = conn.prepareStatement(checkCategory)) {
                chk.setInt(1, categoryId);
                try (ResultSet rs = chk.executeQuery()) {
                    if (!rs.next()) {
                        throw new ValidationException("Invalid category", "Selected category does not exist.");
                    }
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
                ps.setString(1, title.trim());
                ps.setString(2, author.trim());
                ps.setInt(3, categoryId);
                ps.setInt(4, quantity);
                ps.setDouble(5, unitCost);
                ps.setDouble(6, sellingPrice);
                ps.setString(7, createdBy != null ? createdBy.trim() : "system");
                ps.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error adding book", e);
        }
    }

    public void updateQuantity(int id, int quantity) {
        if (id <= 0) throw new IllegalArgumentException("Invalid book id");
        if (quantity < 0) throw new IllegalArgumentException("Quantity cannot be negative");
        String sql = "UPDATE books SET quantity = ? WHERE id = ?";
        try (Connection conn = DBConnectionManager.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, quantity);
            ps.setInt(2, id);
            int updated = ps.executeUpdate();
            if (updated == 0) throw new DataAccessException("No book found to update with id: " + id);
        } catch (SQLException e) {
            throw new DataAccessException("Error updating quantity", e);
        }
    }

    public void updateQuantityAndSellingPrice(int id, int quantity, double sellingPrice) {
        if (id <= 0) throw new IllegalArgumentException("Invalid book id");
        if (quantity < 0) throw new IllegalArgumentException("Quantity cannot be negative");
        if (sellingPrice < 0) throw new IllegalArgumentException("Selling price cannot be negative");
        String sql = "UPDATE books SET quantity = ?, selling_price = ? WHERE id = ?";
        try (Connection conn = DBConnectionManager.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, quantity);
            ps.setDouble(2, sellingPrice);
            ps.setInt(3, id);
            int updated = ps.executeUpdate();
            if (updated == 0) throw new DataAccessException("No book found to update with id: " + id);
        } catch (SQLException e) {
            throw new DataAccessException("Error updating quantity and selling price", e);
        }
    }

    public void deleteBook(int id) {
        if (id <= 0) throw new IllegalArgumentException("Invalid book id");
        String sql = "DELETE FROM books WHERE id = ?";
        try (Connection conn = DBConnectionManager.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int deleted = ps.executeUpdate();
            if (deleted == 0) throw new DataAccessException("No book found to delete with id: " + id);
        } catch (SQLException e) {
            throw new DataAccessException("Error deleting book", e);
        }
    }

    public Book findById(int id) {
        String sql = "SELECT id, title, author, category_id, quantity, unit_cost, selling_price FROM books WHERE id = ?";
        try (Connection conn = DBConnectionManager.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Book b = new Book();
                    b.setId(rs.getInt("id"));
                    b.setTitle(rs.getString("title"));
                    b.setAuthor(rs.getString("author"));
                    b.setCategoryId(rs.getInt("category_id"));
                    b.setQuantity(rs.getInt("quantity"));
                    try { b.setUnitCost(rs.getDouble("unit_cost")); } catch (SQLException ignore) {}
                    try { b.setSellingPrice(rs.getDouble("selling_price")); } catch (SQLException ignore) {}
                    return b;
                }
            }
            return null;
        } catch (SQLException e) {
            throw new DataAccessException("Error fetching book by id: " + id, e);
        }
    }
}
