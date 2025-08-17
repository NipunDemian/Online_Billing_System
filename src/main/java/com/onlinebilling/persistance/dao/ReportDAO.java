package com.onlinebilling.persistance.dao;

import com.onlinebilling.persistance.util.DBConnectionManager;

import java.sql.*;

public class ReportDAO {
    private static ReportDAO instance;
    private ReportDAO() {}
    public static synchronized ReportDAO getInstance() {
        if (instance == null) instance = new ReportDAO();
        return instance;
    }

    public PreparedStatement getInventoryMovement(Connection conn, Timestamp from, Timestamp to) throws SQLException {
        String sql = "SELECT b.id AS book_id, b.title, b.quantity AS current_stock, " +
                "COALESCE(SUM(CASE WHEN so.created_at BETWEEN ? AND ? THEN soi.quantity ELSE 0 END),0) AS sold_qty " +
                "FROM books b " +
                "LEFT JOIN sales_order_item soi ON soi.book_id = b.id " +
                "LEFT JOIN sales_order so ON so.id = soi.sales_order_id " +
                "GROUP BY b.id, b.title, b.quantity " +
                "ORDER BY sold_qty DESC, b.title ASC";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setTimestamp(1, from);
        ps.setTimestamp(2, to);
        return ps;
    }

    public ResultSet getSalesSummary(Connection conn, Timestamp from, Timestamp to) throws SQLException {
        String sql = "SELECT COUNT(DISTINCT so.id) AS orders, " +
                "COALESCE(SUM(soi.quantity),0) AS units, " +
                "COALESCE(SUM(soi.line_total),0) AS revenue, " +
                "CASE WHEN COUNT(DISTINCT so.id)=0 THEN 0 ELSE COALESCE(SUM(soi.line_total),0)/COUNT(DISTINCT so.id) END AS avg_order_value " +
                "FROM sales_order so " +
                "LEFT JOIN sales_order_item soi ON so.id = soi.sales_order_id " +
                "WHERE so.created_at BETWEEN ? AND ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setTimestamp(1, from);
        ps.setTimestamp(2, to);
        return ps.executeQuery();
    }

    public PreparedStatement getSalesByItem(Connection conn, Timestamp from, Timestamp to) throws SQLException {
        String sql = "SELECT soi.book_id, b.title, SUM(soi.quantity) AS qty, " +
                "COALESCE(SUM(soi.line_total),0) AS revenue, " +
                "CASE WHEN SUM(soi.quantity)=0 THEN 0 ELSE SUM(soi.line_total)/SUM(soi.quantity) END AS avg_price " +
                "FROM sales_order so " +
                "JOIN sales_order_item soi ON so.id = soi.sales_order_id " +
                "JOIN books b ON b.id = soi.book_id " +
                "WHERE so.created_at BETWEEN ? AND ? " +
                "GROUP BY soi.book_id, b.title " +
                "ORDER BY qty DESC";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setTimestamp(1, from);
        ps.setTimestamp(2, to);
        return ps;
    }

    public PreparedStatement getSalesByCustomer(Connection conn, Timestamp from, Timestamp to) throws SQLException {
        String sql = "SELECT so.account_number, COALESCE(c.name, '') AS name, " +
                "COUNT(DISTINCT so.id) AS orders, COALESCE(SUM(soi.quantity),0) AS units, COALESCE(SUM(soi.line_total),0) AS spend " +
                "FROM sales_order so " +
                "LEFT JOIN sales_order_item soi ON so.id = soi.sales_order_id " +
                "LEFT JOIN customers c ON c.account_number = so.account_number " +
                "WHERE so.created_at BETWEEN ? AND ? " +
                "GROUP BY so.account_number, c.name " +
                "ORDER BY spend DESC";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setTimestamp(1, from);
        ps.setTimestamp(2, to);
        return ps;
    }

    public PreparedStatement getProfitByItem(Connection conn, Timestamp from, Timestamp to) throws SQLException {
        String sql = "SELECT soi.book_id, b.title, " +
                "SUM(soi.quantity) AS qty, " +
                "COALESCE(SUM(soi.line_total),0) AS revenue, " +
                "COALESCE(SUM(soi.unit_cost * soi.quantity),0) AS cost, " +
                "COALESCE(SUM(soi.line_total) - SUM(soi.unit_cost * soi.quantity),0) AS profit, " +
                "CASE WHEN SUM(soi.line_total)=0 THEN 0 ELSE (SUM(soi.line_total) - SUM(soi.unit_cost * soi.quantity)) / SUM(soi.line_total) END AS margin " +
                "FROM sales_order so " +
                "JOIN sales_order_item soi ON so.id = soi.sales_order_id " +
                "JOIN books b ON b.id = soi.book_id " +
                "WHERE so.created_at BETWEEN ? AND ? " +
                "GROUP BY soi.book_id, b.title " +
                "ORDER BY profit DESC";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setTimestamp(1, from);
        ps.setTimestamp(2, to);
        return ps;
    }

    // Dashboard queries
    public ResultSet getInventorySummary(Connection conn) throws SQLException {
        String sql = "SELECT COUNT(*) AS total_books, COALESCE(SUM(quantity),0) AS total_units FROM books";
        PreparedStatement ps = conn.prepareStatement(sql);
        return ps.executeQuery();
    }

    public PreparedStatement getTop5SoldByItem(Connection conn, Timestamp from, Timestamp to) throws SQLException {
        String sql = "SELECT soi.book_id, b.title, SUM(soi.quantity) AS qty " +
                "FROM sales_order so " +
                "JOIN sales_order_item soi ON so.id = soi.sales_order_id " +
                "JOIN books b ON b.id = soi.book_id " +
                "WHERE so.created_at BETWEEN ? AND ? " +
                "GROUP BY soi.book_id, b.title " +
                "ORDER BY qty DESC LIMIT 5";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setTimestamp(1, from);
        ps.setTimestamp(2, to);
        return ps;
    }

    public PreparedStatement getTop5OrderAmounts(Connection conn, Timestamp from, Timestamp to) throws SQLException {
        String sql = "SELECT so.id AS order_id, so.account_number, COALESCE(SUM(soi.line_total),0) AS amount " +
                "FROM sales_order so " +
                "LEFT JOIN sales_order_item soi ON so.id = soi.sales_order_id " +
                "WHERE so.created_at BETWEEN ? AND ? " +
                "GROUP BY so.id, so.account_number " +
                "ORDER BY amount DESC LIMIT 5";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setTimestamp(1, from);
        ps.setTimestamp(2, to);
        return ps;
    }

    public PreparedStatement getTopCustomersByVisits(Connection conn, Timestamp from, Timestamp to) throws SQLException {
        String sql = "SELECT so.account_number, COALESCE(c.name,'') AS name, COUNT(*) AS visits " +
                "FROM sales_order so " +
                "LEFT JOIN customers c ON c.account_number = so.account_number " +
                "WHERE so.created_at BETWEEN ? AND ? " +
                "GROUP BY so.account_number, c.name " +
                "ORDER BY visits DESC LIMIT 5";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setTimestamp(1, from);
        ps.setTimestamp(2, to);
        return ps;
    }

    public ResultSet getCustomerCount(Connection conn) throws SQLException {
        String sql = "SELECT COUNT(*) AS total_customers FROM customers";
        PreparedStatement ps = conn.prepareStatement(sql);
        return ps.executeQuery();
    }

    public Connection getConnection() throws SQLException {
        return DBConnectionManager.getInstance().getConnection();
    }
}
