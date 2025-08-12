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
        body { display: flex; min-height: 100vh; flex-direction: column; }
        .sidebar { height: 100vh; position: fixed; top: 0; left: 0; width: 250px; background-color: #343a40; padding-top: 20px; color: white; }
        .sidebar a { color: white; padding: 10px 20px; display: block; text-decoration: none; }
        .sidebar a:hover { background-color: #495057; }
        .submenu { padding-left: 30px; display: none; }
        .menu:hover .submenu { display: block; }
        .main-content { margin-left: 250px; padding: 20px; flex: 1; }
        .header { background-color: #f8f9fa; padding: 10px 20px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #dee2e6; }
        .footer { background-color: #f8f9fa; padding: 10px; text-align: center; border-top: 1px solid #dee2e6; }
        .content-container { max-width: 800px; }
    </style>
    <script>
        function goBackToList(){
            var ctx = '<%= request.getContextPath() %>';
            window.location.href = ctx + '/User';
        }
    </script>
    
</head>
<body class="bg-light">
<%@ include file="includes/sidebar.jspf" %>

<div class="main-content">
    <%@ include file="includes/navbar.jspf" %>

    <div class="content mt-4">
        <div class="content-container mx-auto">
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
    </div>

    <%@ include file="includes/footer.jspf" %>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
