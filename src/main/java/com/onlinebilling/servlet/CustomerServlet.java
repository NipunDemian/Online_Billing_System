package com.onlinebilling.servlet;

import com.onlinebilling.persistance.dao.CustomerDAO;
import com.onlinebilling.business.customer.model.Customer;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet(urlPatterns = {"/addCustomer", "/listCustomers"})
public class CustomerServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String path = req.getServletPath();

        if ("/addCustomer".equals(path)) {
            // Forward to form
            req.getRequestDispatcher("/WEB-INF/views/customer_new.jsp").forward(req, resp);

        } else if ("/listCustomers".equals(path)) {
            // Get list and forward to list page
            List<Customer> customers = CustomerDAO.getInstance().getAllCustomers();
            req.setAttribute("customerList", customers);
            req.getRequestDispatcher("/WEB-INF/views/customer_list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String path = req.getServletPath();

        if ("/addCustomer".equals(path)) {
            try {
                String accNum = req.getParameter("accountNumber");
                String name = req.getParameter("name");
                String address = req.getParameter("address");
                String telephone = req.getParameter("telephone");
                int units = Integer.parseInt(req.getParameter("unitsConsumed"));

                Customer customer = new Customer(accNum, name, address, telephone, units);
                boolean success = CustomerDAO.getInstance().addCustomer(customer);

                if (success) {
                    resp.sendRedirect("listCustomers");
                } else {
                    req.setAttribute("error", "Failed to add customer.");
                    req.getRequestDispatcher("/WEB-INF/views/customer_new.jsp").forward(req, resp);
                }

            } catch (NumberFormatException e) {
                req.setAttribute("error", "Invalid input!");
                req.getRequestDispatcher("/WEB-INF/views/customer_new.jsp").forward(req, resp);
            }
        }
    }
}
