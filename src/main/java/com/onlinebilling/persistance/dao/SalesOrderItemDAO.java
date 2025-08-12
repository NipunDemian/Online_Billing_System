package com.onlinebilling.persistance.dao;

import com.onlinebilling.business.sales.model.SalesOrderItem;
import com.onlinebilling.exception.DataAccessException;
import com.onlinebilling.persistance.util.DBConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SalesOrderItemDAO {
    private static SalesOrderItemDAO instance;
    private SalesOrderItemDAO() {}
    public static synchronized SalesOrderItemDAO getInstance() {
        if (instance == null) instance = new SalesOrderItemDAO();
        return instance;
    }

    public void insert(SalesOrderItem item) {
        String sql = "INSERT INTO sales_order_item (sales_order_id, book_id, quantity, unit_price, unit_cost, line_total) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnectionManager.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, item.getSalesOrderId());
            ps.setInt(2, item.getBookId());
            ps.setInt(3, item.getQuantity());
            ps.setDouble(4, item.getUnitPrice());
            ps.setDouble(5, item.getUnitCost());
            ps.setDouble(6, item.getLineTotal());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("Error inserting sales order item", e);
        }
    }
}
