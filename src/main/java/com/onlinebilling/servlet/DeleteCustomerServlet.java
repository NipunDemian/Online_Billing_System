package com.onlinebilling.servlet;

import com.onlinebilling.business.User.model.User;
import com.onlinebilling.persistance.dao.CustomerDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/deleteCustomer")
public class DeleteCustomerServlet extends HttpServlet {

    private CustomerDAO customerDAO;

    @Override
    public void init() throws ServletException {
        customerDAO = CustomerDAO.getInstance();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String accountNumber = req.getParameter("accountNumber");
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/Customer");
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

        customerDAO.softDeleteCustomer(accountNumber, deletedBy);
        // Set toast on redirect
        HttpSession s = req.getSession(true);
        s.setAttribute("toastType", "warning");
        s.setAttribute("toastMessage", "Customer deleted.");
        resp.sendRedirect(req.getContextPath() + "/Customer");
    }
}
