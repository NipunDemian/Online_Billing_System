package com.onlinebilling.servlet;

import com.onlinebilling.business.customer.service.CustomerService;
import com.onlinebilling.persistance.dao.CustomerDAO;
import com.onlinebilling.business.customer.model.Customer;
import com.onlinebilling.exception.ValidationException;
import com.onlinebilling.business.User.model.User;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

@WebServlet("/Customer")
public class CustomerServlet extends HttpServlet {
    public CustomerDAO customerDAO;
    private CustomerService customerService;

    @Override
    public void init() {
        customerService = new CustomerService();
        customerDAO = CustomerDAO.getInstance();
    }


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("new".equals(action)) {
            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/customer_new.jsp");
            dispatcher.forward(request, response);
        } else if ("edit".equals(action)) {
            // Load customer by account number and forward to edit page with data
            String accountNumber = request.getParameter("accountNumber");
            if (accountNumber != null && !accountNumber.trim().isEmpty()) {
                Customer customer = customerDAO.findCustomerByAccountNumber(accountNumber);
                if (customer != null) {
                    request.setAttribute("customer", customer);
                    RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/customer_edit.jsp");
                    dispatcher.forward(request, response);
                    return;
                } else {
                    request.setAttribute("errorMessage", "Customer not found for account number: " + accountNumber);
                }
            } else {
                request.setAttribute("errorMessage", "Account number is required to edit a customer");
            }
            // Fall back to list with error
            List<Customer> customers = customerDAO.getAllCustomers();
            request.setAttribute("customers", customers);
            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/customer_list.jsp");
            dispatcher.forward(request, response);
        }else {
            // List customers
            List<Customer> customers = customerDAO.getAllCustomers();
            request.setAttribute("customers", customers);
            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/customer_list.jsp");
            dispatcher.forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        String accountNumber = request.getParameter("accountNumber");
        String name = request.getParameter("name");
        String address = request.getParameter("address");
        String telephone = request.getParameter("telephone");
        String email = request.getParameter("email");

        Customer customer = new Customer();
        customer.setAccountNumber(accountNumber);
        customer.setName(name);
        customer.setAddress(address);
        customer.setTelephone(telephone);
        customer.setEmail(email);

        if ("new".equals(action)){
            try {
                // Set audit fields
                HttpSession session = request.getSession(false);
                if (session != null) {
                    Object u = session.getAttribute("user");
                    if (u instanceof User) {
                        customer.setCreatedBy(((User) u).getUsername());
                    }
                }
                customer.setCreatedDate(new Timestamp(System.currentTimeMillis()));
                customerService.addCustomer(customer);
                response.sendRedirect(request.getContextPath() + "/Customer");
            } catch (ValidationException | IllegalArgumentException e) {
                request.setAttribute("errorMessage", e.getMessage());
                request.setAttribute("customer", customer);
                RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/customer_new.jsp");
                dispatcher.forward(request, response);
            }
        }
        else if("edit".equals(action)){
           // customerDAO.addCustomer(customer);
            // Only allow updating units on edit
            try {
                String unitsStr = request.getParameter("unitsConsumed");
                if (unitsStr != null && !unitsStr.trim().isEmpty()) {
                    customer.setUnitsConsumed(Integer.parseInt(unitsStr));
                }
            } catch (NumberFormatException nfe) {
                request.setAttribute("errorMessage", "Units consumed must be a valid number");
                request.setAttribute("customer", customer);
                RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/customer_edit.jsp");
                dispatcher.forward(request, response);
                return;
            }
            try {
                customerService.addCustomer(customer);
                response.sendRedirect(request.getContextPath() + "/Customer");
            } catch (ValidationException | IllegalArgumentException e) {
                request.setAttribute("errorMessage", e.getMessage());
                request.setAttribute("customer", customer);
                RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/customer_edit.jsp");
                dispatcher.forward(request, response);
            }
        }


        //response.sendRedirect(request.getContextPath() + "/Customer");
    }
}

