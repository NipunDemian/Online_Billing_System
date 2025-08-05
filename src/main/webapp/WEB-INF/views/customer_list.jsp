<%--
  Created by IntelliJ IDEA.
  User: nipun
  Date: 8/4/2025
  Time: 10:22 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page import="com.onlinebilling.business.customer.model.Customer" %>
<%@ page import="java.util.List" %>
<%@ page import="com.onlinebilling.persistance.dao.CustomerDAO" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Customer List</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-5">
    <h2>Customer List</h2>
    <table class="table table-bordered table-striped mt-4">
        <thead class="table-dark">
        <tr>
            <th>Account Number</th>
            <th>Name</th>
            <th>Address</th>
            <th>Telephone</th>
            <th>Units Consumed</th>
        </tr>
        </thead>
        <tbody>
        <%
            List<Customer> customers = CustomerDAO.getInstance().getAllCustomers();
            for (Customer c : customers) {
        %>
        <tr>
            <td><%= c.getAccountNumber() %></td>
            <td><%= c.getName() %></td>
            <td><%= c.getAddress() %></td>
            <td><%= c.getTelephone() %></td>
            <td><%= c.getUnitsConsumed() %></td>
        </tr>
        <% } %>
        </tbody>
    </table>
</div>
</body>
</html>

