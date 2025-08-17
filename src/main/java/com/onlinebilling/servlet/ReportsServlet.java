package com.onlinebilling.servlet;

import com.onlinebilling.persistance.dao.ReportDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@WebServlet(name = "ReportsServlet", urlPatterns = {"/ReportsExport", "/Reports"})
public class ReportsServlet extends HttpServlet {

    private ReportDAO reportDAO;

    @Override
    public void init() throws ServletException {
        reportDAO = ReportDAO.getInstance();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String servletPath = req.getServletPath();
        String type = param(req, "type", "");
        String fromStr = req.getParameter("from");
        String toStr = req.getParameter("to");

        // If user hits /Reports (UI pages), forward to separate JSPs and avoid navbar collisions
        if ("/Reports".equals(servletPath)) {
            java.time.LocalDate today = java.time.LocalDate.now();
            String def = today.toString();
            String fromUi = (fromStr == null || fromStr.isEmpty()) ? def : fromStr;
            String toUi = (toStr == null || toStr.isEmpty()) ? def : toStr;
            req.setAttribute("from", fromUi);
            req.setAttribute("to", toUi);
            String view = param(req, "view", "summary");

            // Prepare data for UI tables
            try (Connection conn = com.onlinebilling.persistance.util.DBConnectionManager.getInstance().getConnection()) {
                java.time.LocalDate fromDate = java.time.LocalDate.parse(fromUi);
                java.time.LocalDate toDate = java.time.LocalDate.parse(toUi);
                java.sql.Timestamp fromTs = java.sql.Timestamp.valueOf(fromDate.atStartOfDay());
                java.sql.Timestamp toTs = java.sql.Timestamp.valueOf(toDate.plusDays(1).atStartOfDay().minusNanos(1));

                switch (view) {
                    case "item": {
                        try (PreparedStatement ps = ReportDAO.getInstance().getSalesByItem(conn, fromTs, toTs);
                             ResultSet rs = ps.executeQuery()) {
                            java.util.List<java.util.Map<String, Object>> rows = new java.util.ArrayList<>();
                            while (rs.next()) {
                                java.util.Map<String, Object> m = new java.util.HashMap<>();
                                m.put("book_id", rs.getInt("book_id"));
                                m.put("title", rs.getString("title"));
                                m.put("qty", rs.getLong("qty"));
                                m.put("revenue", rs.getBigDecimal("revenue"));
                                m.put("avg_price", rs.getBigDecimal("avg_price"));
                                rows.add(m);
                            }
                            req.setAttribute("rows", rows);
                        }
                        break;
                    }
                    case "customer": {
                        try (PreparedStatement ps = ReportDAO.getInstance().getSalesByCustomer(conn, fromTs, toTs);
                             ResultSet rs = ps.executeQuery()) {
                            java.util.List<java.util.Map<String, Object>> rows = new java.util.ArrayList<>();
                            while (rs.next()) {
                                java.util.Map<String, Object> m = new java.util.HashMap<>();
                                m.put("account_number", rs.getString("account_number"));
                                m.put("name", rs.getString("name"));
                                m.put("orders", rs.getLong("orders"));
                                m.put("units", rs.getLong("units"));
                                m.put("spend", rs.getBigDecimal("spend"));
                                rows.add(m);
                            }
                            req.setAttribute("rows", rows);
                        }
                        break;
                    }
                    case "profit": {
                        try (PreparedStatement ps = ReportDAO.getInstance().getProfitByItem(conn, fromTs, toTs);
                             ResultSet rs = ps.executeQuery()) {
                            java.util.List<java.util.Map<String, Object>> rows = new java.util.ArrayList<>();
                            while (rs.next()) {
                                java.util.Map<String, Object> m = new java.util.HashMap<>();
                                m.put("book_id", rs.getInt("book_id"));
                                m.put("title", rs.getString("title"));
                                m.put("qty", rs.getLong("qty"));
                                m.put("revenue", rs.getBigDecimal("revenue"));
                                m.put("cost", rs.getBigDecimal("cost"));
                                m.put("profit", rs.getBigDecimal("profit"));
                                m.put("margin", rs.getBigDecimal("margin"));
                                rows.add(m);
                            }
                            req.setAttribute("rows", rows);
                        }
                        break;
                    }
                    case "inventory": {
                        try (PreparedStatement ps = ReportDAO.getInstance().getInventoryMovement(conn, fromTs, toTs);
                             ResultSet rs = ps.executeQuery()) {
                            java.util.List<java.util.Map<String, Object>> rows = new java.util.ArrayList<>();
                            while (rs.next()) {
                                java.util.Map<String, Object> m = new java.util.HashMap<>();
                                m.put("book_id", rs.getInt("book_id"));
                                m.put("title", rs.getString("title"));
                                m.put("current_stock", rs.getInt("current_stock"));
                                m.put("sold_qty", rs.getLong("sold_qty"));
                                rows.add(m);
                            }
                            req.setAttribute("rows", rows);
                        }
                        break;
                    }
                    case "summary":
                    default: {
                        try (ResultSet rs = ReportDAO.getInstance().getSalesSummary(conn, fromTs, toTs)) {
                            if (rs.next()) {
                                java.util.Map<String, Object> m = new java.util.HashMap<>();
                                m.put("orders", rs.getLong("orders"));
                                m.put("units", rs.getLong("units"));
                                m.put("revenue", rs.getBigDecimal("revenue"));
                                m.put("avg_order_value", rs.getBigDecimal("avg_order_value"));
                                req.setAttribute("summary", m);
                            }
                        }
                        break;
                    }
                }
            } catch (Exception e) {
                // Provide a friendly message in UI if DB fails
                req.setAttribute("reportError", e.getMessage());
            }

            String jsp;
            switch (view) {
                case "item": jsp = "/WEB-INF/views/reports/report_items.jsp"; break;
                case "customer": jsp = "/WEB-INF/views/reports/report_customers.jsp"; break;
                case "profit": jsp = "/WEB-INF/views/reports/report_profit.jsp"; break;
                case "inventory": jsp = "/WEB-INF/views/reports/report_inventory.jsp"; break;
                case "summary":
                default: jsp = "/WEB-INF/views/reports/report_summary.jsp"; break;
            }
            jakarta.servlet.RequestDispatcher rd = req.getRequestDispatcher(jsp);
            rd.forward(req, resp);
            return;
        }

        Timestamp fromTs;
        Timestamp toTs;
        try {
            // Accept yyyy-MM-dd (inclusive day range)
            DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate fromD = LocalDate.parse(fromStr, df);
            LocalDate toD = LocalDate.parse(toStr, df);
            LocalDateTime fromDt = fromD.atStartOfDay();
            LocalDateTime toDt = toD.atTime(LocalTime.MAX); // inclusive end of day
            fromTs = Timestamp.valueOf(fromDt);
            toTs = Timestamp.valueOf(toDt);
        } catch (Exception e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid date format. Use yyyy-MM-dd");
            return;
        }

        resp.setContentType("text/csv;charset=UTF-8");
        String fileName = String.format("report_%s_%s_to_%s.csv", type, fromStr, toStr);
        resp.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

        try (Connection conn = reportDAO.getConnection();
             PrintWriter out = resp.getWriter()) {

            switch (type) {
                case "summary":
                    exportSalesSummary(conn, fromTs, toTs, out);
                    break;
                case "item":
                    exportSalesByItem(conn, fromTs, toTs, out);
                    break;
                case "customer":
                    exportSalesByCustomer(conn, fromTs, toTs, out);
                    break;
                case "profit":
                    exportProfitByItem(conn, fromTs, toTs, out);
                    break;
                case "inventory":
                    exportInventory(conn, fromTs, toTs, out);
                    break;
                default:
                    resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Unknown report type");
            }
        } catch (SQLException e) {
            throw new ServletException("Database error generating report: " + e.getMessage(), e);
        }
    }

    private void exportSalesSummary(Connection conn, Timestamp from, Timestamp to, PrintWriter out) throws SQLException {
        out.println("orders,units,revenue,avg_order_value");
        try (ResultSet rs = ReportDAO.getInstance().getSalesSummary(conn, from, to)) {
            if (rs.next()) {
                long orders = rs.getLong("orders");
                long units = rs.getLong("units");
                double revenue = rs.getDouble("revenue");
                double aov = rs.getDouble("avg_order_value");
                out.printf("%d,%d,%.2f,%.2f%n", orders, units, revenue, aov);
            } else {
                out.println("0,0,0.00,0.00");
            }
        }
    }

    private void exportSalesByItem(Connection conn, Timestamp from, Timestamp to, PrintWriter out) throws SQLException {
        out.println("book_id,title,qty,revenue,avg_price");
        try (PreparedStatement ps = ReportDAO.getInstance().getSalesByItem(conn, from, to);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int bookId = rs.getInt("book_id");
                String title = rs.getString("title");
                long qty = rs.getLong("qty");
                double revenue = rs.getDouble("revenue");
                double avgPrice = rs.getDouble("avg_price");
                out.printf("%d,%s,%d,%.2f,%.2f%n", bookId, csv(title), qty, revenue, avgPrice);
            }
        }
    }

    private void exportSalesByCustomer(Connection conn, Timestamp from, Timestamp to, PrintWriter out) throws SQLException {
        out.println("account_number,name,orders,units,spend");
        try (PreparedStatement ps = ReportDAO.getInstance().getSalesByCustomer(conn, from, to);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String acc = rs.getString("account_number");
                String name = rs.getString("name");
                long orders = rs.getLong("orders");
                long units = rs.getLong("units");
                double spend = rs.getDouble("spend");
                out.printf("%s,%s,%d,%d,%.2f%n", csv(acc), csv(name), orders, units, spend);
            }
        }
    }

    private void exportProfitByItem(Connection conn, Timestamp from, Timestamp to, PrintWriter out) throws SQLException {
        out.println("book_id,title,qty,revenue,cost,profit,margin");
        try (PreparedStatement ps = ReportDAO.getInstance().getProfitByItem(conn, from, to);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int bookId = rs.getInt("book_id");
                String title = rs.getString("title");
                long qty = rs.getLong("qty");
                double revenue = rs.getDouble("revenue");
                double cost = rs.getDouble("cost");
                double profit = rs.getDouble("profit");
                double margin = rs.getDouble("margin");
                out.printf("%d,%s,%d,%.2f,%.2f,%.2f,%.4f%n", bookId, csv(title), qty, revenue, cost, profit, margin);
            }
        }
    }

    private String param(HttpServletRequest req, String name, String defVal) {
        String v = req.getParameter(name);
        return (v == null || v.trim().isEmpty()) ? defVal : v.trim();
    }

    // Minimal CSV escaping: wrap in quotes if contains comma, quote, or newline; double the quotes inside
    private String csv(String v) {
        if (v == null) return "";
        boolean needQuotes = v.contains(",") || v.contains("\"") || v.contains("\n") || v.contains("\r");
        String s = v.replace("\"", "\"\"");
        return needQuotes ? ("\"" + s + "\"") : s;
    }

    private void exportInventory(Connection conn, Timestamp from, Timestamp to, PrintWriter out) throws SQLException {
        out.println("book_id,title,current_stock,sold_qty");
        try (PreparedStatement ps = ReportDAO.getInstance().getInventoryMovement(conn, from, to);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int bookId = rs.getInt("book_id");
                String title = rs.getString("title");
                int currentStock = rs.getInt("current_stock");
                long soldQty = rs.getLong("sold_qty");
                out.printf("%d,%s,%d,%d%n", bookId, csv(title), currentStock, soldQty);
            }
        }
    }
}
