package com.onlinebilling.servlet;

import com.onlinebilling.business.customer.service.CustomerService;
import com.onlinebilling.persistance.dao.CustomerDAO;
import com.onlinebilling.business.customer.model.Customer;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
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
            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/customer_edit.jsp");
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
        int unitsConsumed = Integer.parseInt(request.getParameter("unitsConsumed"));

        Customer customer = new Customer();
        customer.setAccountNumber(accountNumber);
        customer.setName(name);
        customer.setAddress(address);
        customer.setTelephone(telephone);
        customer.setUnitsConsumed(unitsConsumed);

        if ("new".equals(action)){
            customerDAO.addCustomer(customer);
            customerService.addCustomer(customer); // ✅ use service
        }
        else if("edit".equals(action)){
            customerDAO.addCustomer(customer);
            customerService.addCustomer(customer); // ✅ use service
        }

        try {
            customerService.addCustomer(customer);
            response.sendRedirect(request.getContextPath() + "/Customer");
        } catch (IllegalArgumentException e) {
            request.setAttribute("errorMessage", e.getMessage());
            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/customer_new.jsp");
            dispatcher.forward(request, response);
        }
        //response.sendRedirect(request.getContextPath() + "/Customer");
    }
}

