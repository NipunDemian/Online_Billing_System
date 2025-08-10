package com.onlinebilling.servlet;

import com.onlinebilling.business.User.model.User;
import com.onlinebilling.persistance.dao.UserDAO;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

@WebServlet("/User")
public class UserServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        userDAO = UserDAO.getInstance();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("new".equalsIgnoreCase(action)) {
            RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/user_new.jsp");
            rd.forward(req, resp);
            return;
        }

        // default: list users
        List<User> users = userDAO.getAllUsers();
        req.setAttribute("users", users);
        RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/user_list.jsp");
        rd.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("new".equalsIgnoreCase(action)) {
            String username = req.getParameter("username");
            String password = req.getParameter("password");
            String role = req.getParameter("role");

            // Basic validation
            if (username == null || username.trim().isEmpty() ||
                password == null || password.trim().isEmpty() ||
                role == null || role.trim().isEmpty()) {
                req.setAttribute("error", "All fields are required");
                RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/user_new.jsp");
                rd.forward(req, resp);
                return;
            }

            role = role.trim().toUpperCase();
            if (!("STAFF".equals(role) || "ADMIN".equals(role))) {
                req.setAttribute("error", "Invalid role selected");
                RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/user_new.jsp");
                rd.forward(req, resp);
                return;
            }

            User u = new User();
            u.setUsername(username.trim());
            u.setPassword(password.trim()); // Note: consider hashing in production
            u.setRole(role);

            String createdBy = "system";
            HttpSession session = req.getSession(false);
            if (session != null) {
                Object su = session.getAttribute("user");
                if (su instanceof User) {
                    createdBy = ((User) su).getUsername();
                }
            }
            u.setCreatedBy(createdBy);
            u.setCreatedDate(new Timestamp(System.currentTimeMillis()));

            try {
                userDAO.addUser(u);
                resp.sendRedirect(req.getContextPath() + "/User");
            } catch (Exception e) {
                req.setAttribute("error", e.getMessage());
                req.setAttribute("username", username);
                req.setAttribute("role", role);
                RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/user_new.jsp");
                rd.forward(req, resp);
            }
            return;
        }

        resp.sendRedirect(req.getContextPath() + "/User");
    }
}
