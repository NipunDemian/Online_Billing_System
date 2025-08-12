<%--
  Created by IntelliJ IDEA.
  User: nipun
  Date: 8/3/2025
  Time: 9:12 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.onlinebilling.business.User.model.User" %>
<%@ page session="true" %>
<%
    User loggedInUser = (User) session.getAttribute("user");
    if (loggedInUser == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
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
        .main-content {
            margin-left: 250px;
            padding: 20px;
            flex: 1;
        }
    </style>
</head>
<body>
<%@ include file="includes/sidebar.jspf" %>

<div class="main-content">
    <%@ include file="includes/navbar.jspf" %>

    <div class="content mt-4">
        <%@ include file="includes/toast.jspf" %>
        <h3>Welcome to the Online Billing System Dashboard</h3>
        <p>Select an option from the sidebar to get started.</p>
    </div>

    <%@ include file="includes/footer.jspf" %>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

