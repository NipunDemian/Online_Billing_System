<%--
  Created by IntelliJ IDEA.
  User: nipun
  Date: 8/9/2025
  Time: 8:46 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Create User</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .container { max-width: 720px; }
    </style>
    <script>
        function goBackToList(){
            var ctx = '<%= request.getContextPath() %>';
            window.location.href = ctx + '/User';
        }
    </script>
    
</head>
<body class="bg-light">
<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h3>Create User</h3>
        <button class="btn btn-secondary" type="button" onclick="goBackToList()">Back to List</button>
    </div>

    <%
        String error = (String) request.getAttribute("error");
        String usernameVal = (String) request.getAttribute("username");
        String roleVal = (String) request.getAttribute("role");
    %>
    <% if (error != null) { %>
        <div class="alert alert-danger"><%= error %></div>
    <% } %>

    <form method="post" action="<%= request.getContextPath() %>/User?action=new" class="card card-body shadow-sm">
        <div class="mb-3">
            <label for="username" class="form-label">Username</label>
            <input type="text" class="form-control" id="username" name="username" value="<%= usernameVal != null ? usernameVal : "" %>" required>
        </div>
        <div class="mb-3">
            <label for="password" class="form-label">Password</label>
            <input type="password" class="form-control" id="password" name="password" required>
        </div>
        <div class="mb-3">
            <label for="role" class="form-label">Role</label>
            <select class="form-select" id="role" name="role" required>
                <option value="">Select role</option>
                <option value="STAFF" <%= "STAFF".equalsIgnoreCase(roleVal != null ? roleVal : "") ? "selected" : "" %>>STAFF</option>
                <option value="ADMIN" <%= "ADMIN".equalsIgnoreCase(roleVal != null ? roleVal : "") ? "selected" : "" %>>ADMIN</option>
            </select>
        </div>
        <div class="d-flex gap-2">
            <button type="submit" class="btn btn-primary">Create</button>
            <button type="button" class="btn btn-outline-secondary" onclick="goBackToList()">Cancel</button>
        </div>
    </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
