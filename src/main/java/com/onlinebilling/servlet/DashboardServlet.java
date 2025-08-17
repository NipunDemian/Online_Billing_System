package com.onlinebilling.servlet;

import com.onlinebilling.persistance.dao.ReportDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    private ReportDAO reportDAO;

    @Override
    public void init() throws ServletException {
        reportDAO = ReportDAO.getInstance();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            // User not logged in
            resp.sendRedirect("login");
            return;
        }

        // Compute ranges
        LocalDate today = LocalDate.now();
        LocalDate weekStart = today.minusDays(6); // last 7 days inclusive
        LocalDateTime fromWeek = weekStart.atStartOfDay();
        LocalDateTime toWeek = today.atTime(LocalTime.MAX);
        LocalDate last30Start = today.minusDays(29);
        LocalDateTime from30 = last30Start.atStartOfDay();
        LocalDateTime to30 = today.atTime(LocalTime.MAX);

        Timestamp weekFromTs = Timestamp.valueOf(fromWeek);
        Timestamp weekToTs = Timestamp.valueOf(toWeek);
        Timestamp from30Ts = Timestamp.valueOf(from30);
        Timestamp to30Ts = Timestamp.valueOf(to30);

        try (Connection conn = reportDAO.getConnection()) {
            // Inventory summary
            try (ResultSet rs = reportDAO.getInventorySummary(conn)) {
                if (rs.next()) {
                    req.setAttribute("inv_total_books", rs.getLong("total_books"));
                    req.setAttribute("inv_total_units", rs.getLong("total_units"));
                }
            }

            // Total customers
            try (ResultSet rs = reportDAO.getCustomerCount(conn)) {
                if (rs.next()) {
                    req.setAttribute("total_customers", rs.getLong("total_customers"));
                }
            }

            // Top 5 sold items this week
            List<Map<String, Object>> topSold = new ArrayList<>();
            try (PreparedStatement ps = reportDAO.getTop5SoldByItem(conn, weekFromTs, weekToTs);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Map<String, Object> m = new HashMap<>();
                    m.put("book_id", rs.getInt("book_id"));
                    m.put("title", rs.getString("title"));
                    m.put("qty", rs.getLong("qty"));
                    topSold.add(m);
                }
            }
            req.setAttribute("top_sold", topSold);

            // Top 5 sales amounts (orders) this week
            List<Map<String, Object>> topAmounts = new ArrayList<>();
            try (PreparedStatement ps = reportDAO.getTop5OrderAmounts(conn, weekFromTs, weekToTs);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Map<String, Object> m = new HashMap<>();
                    m.put("order_id", rs.getInt("order_id"));
                    m.put("account_number", rs.getString("account_number"));
                    m.put("amount", rs.getBigDecimal("amount"));
                    topAmounts.add(m);
                }
            }
            req.setAttribute("top_amounts", topAmounts);

            // Frequently visited customers (last 30 days)
            List<Map<String, Object>> topVisits = new ArrayList<>();
            try (PreparedStatement ps = reportDAO.getTopCustomersByVisits(conn, from30Ts, to30Ts);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Map<String, Object> m = new HashMap<>();
                    m.put("account_number", rs.getString("account_number"));
                    m.put("name", rs.getString("name"));
                    m.put("visits", rs.getLong("visits"));
                    topVisits.add(m);
                }
            }
            req.setAttribute("top_visits", topVisits);

        } catch (SQLException e) {
            req.setAttribute("dashboardError", e.getMessage());
        }

        req.setAttribute("week_from", weekStart.toString());
        req.setAttribute("week_to", today.toString());
        req.setAttribute("last30_from", last30Start.toString());
        req.setAttribute("last30_to", today.toString());

        // Forward to the dashboard view
        req.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(req, resp);
    }
}
