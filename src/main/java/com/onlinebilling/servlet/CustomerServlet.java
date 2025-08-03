package com.onlinebilling.persistance.servlet;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/customer")
public class CustomerServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        switch (action != null ? action : "list") {
            case "add":
                req.getRequestDispatcher("/WEB-INF/views/add_customer.jsp").forward(req, resp);
                break;
            case "edit":
                // Load customer data by ID and forward to edit_customer.jsp
                break;
            case "list":
                // Load all customers from DB
                req.getRequestDispatcher("/WEB-INF/views/list_customers.jsp").forward(req, resp);
                break;
            default:
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        switch (action) {
            case "add":
                // Validate input
                // Insert into DB using CustomerDAO
                resp.sendRedirect("customer?action=list");
                break;
            case "edit":
                // Update customer in DB
                break;
            case "delete":
                // Delete from DB
                break;
            default:
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
}
