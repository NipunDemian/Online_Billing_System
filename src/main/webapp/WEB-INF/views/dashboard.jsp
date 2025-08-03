<%--
  Created by IntelliJ IDEA.
  User: nipun
  Date: 8/3/2025
  Time: 9:12 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" %>
<%
    String username = (String) session.getAttribute("user");
    if (username == null) {
        response.sendRedirect("login");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            display: flex;
            min-height: 100vh;
            flex-direction: column;
        }
        .sidebar {
            height: 100vh;
            position: fixed;
            top: 0;
            left: 0;
            width: 250px;
            background-color: #343a40;
            padding-top: 20px;
            color: white;
        }
        .sidebar a {
            color: white;
            padding: 10px 20px;
            display: block;
            text-decoration: none;
        }
        .sidebar a:hover {
            background-color: #495057;
        }
        .main-content {
            margin-left: 250px;
            padding: 20px;
            flex: 1;
        }
        .header {
            background-color: #f8f9fa;
            padding: 10px 20px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            border-bottom: 1px solid #dee2e6;
        }
        .footer {
            background-color: #f8f9fa;
            padding: 10px;
            text-align: center;
            border-top: 1px solid #dee2e6;
        }
        .submenu {
            padding-left: 30px;
            display: none;
        }
        .menu:hover .submenu {
            display: block;
        }
    </style>
</head>
<body>
<div class="sidebar">
    <h4 class="text-center">📚 Pahana Edu</h4>
    <div class="menu">
        <a href="#">Manage Inventory</a>
        <div class="submenu">
            <a href="#">Add Book</a>
            <a href="#">Edit Book Details</a>
            <a href="#">Remove Books</a>
        </div>
    </div>
    <div class="menu">
        <a href="#">Manage User</a>
        <div class="submenu">
            <a href="#">Add User</a>
            <a href="#">Edit User</a>
            <a href="#">Remove User</a>
        </div>
    </div>
    <div class="menu">
        <a href="#">Manage Customer</a>
        <div class="submenu">
            <a href="${pageContext.request.contextPath}/add-customer" class="nav-link">Add New Customer</a>
            <a href="${pageContext.request.contextPath}/list-customers" class="nav-link">View All Customers</a>
            <a href="#">Edit Customer</a>
            <a href="#">Remove Customer</a>
        </div>
    </div>
    <div class="menu">
        <a href="#">Reports</a>
        <div class="submenu">
            <a href="#">Sales Report</a>
            <a href="#">Inventory Report</a>
            <a href="#">Customer Report</a>
        </div>
    </div>
</div>

<div class="main-content">
    <div class="header">
        <h5>Dashboard</h5>
        <div>
            <span>Welcome, <strong><%= username %></strong></span>
            <a href="logout" class="btn btn-sm btn-outline-secondary ms-2">Logout</a>
        </div>
    </div>

    <div class="content mt-4">
        <h3>Welcome to the Online Billing System Dashboard</h3>
        <p>Select an option from the sidebar to get started.</p>
    </div>

    <div class="footer mt-auto">
        &copy; 2025 Pahana Edu. All rights reserved.
    </div>
</div>

</body>
</html>

