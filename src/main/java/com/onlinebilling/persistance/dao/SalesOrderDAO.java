package com.onlinebilling.persistance.dao;

import com.onlinebilling.business.sales.model.SalesOrder;
import com.onlinebilling.exception.DataAccessException;
import com.onlinebilling.persistance.util.DBConnectionManager;

import java.sql.*;

public class SalesOrderDAO {
    private static SalesOrderDAO instance;
    private SalesOrderDAO() {}
    public static synchronized SalesOrderDAO getInstance() {
        if (instance == null) instance = new SalesOrderDAO();
        return instance;
    }

    public int insert(SalesOrder order) {
        String sql = "INSERT INTO sales_order (customer_account_number, total_amount, created_at, created_by) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnectionManager.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, order.getCustomerAccountNumber());
            ps.setDouble(2, order.getTotalAmount());
            ps.setTimestamp(3, order.getCreatedAt() != null ? order.getCreatedAt() : new Timestamp(System.currentTimeMillis()));
            ps.setString(4, order.getCreatedBy());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
            throw new DataAccessException("Failed to retrieve generated sales order ID");
        } catch (SQLException e) {
            throw new DataAccessException("Error inserting sales order", e);
        }
    }
}
