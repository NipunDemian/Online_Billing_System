package com.onlinebilling.servlet;

import com.onlinebilling.business.User.model.User;
import com.onlinebilling.persistance.dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/deleteUser")
public class DeleteUserServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        userDAO = UserDAO.getInstance();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        if (username == null || username.trim().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/User");
            return;
        }

        String deletedBy = "system";
        HttpSession session = req.getSession(false);
        if (session != null) {
            Object u = session.getAttribute("user");
            if (u instanceof User) {
                deletedBy = ((User) u).getUsername();
            }
        }

        try {
            userDAO.softDeleteUser(username, deletedBy);
        } catch (Exception ignored) {
            // Optionally set a flash/error attribute mechanism if available
        }
        // Set toast on redirect
        HttpSession s = req.getSession(true);
        s.setAttribute("toastType", "warning");
        s.setAttribute("toastMessage", "User deleted.");
        resp.sendRedirect(req.getContextPath() + "/User");
    }
}
