<%--
  Created by IntelliJ IDEA.
  User: nipun
  Date: 8/3/2025
  Time: 7:57 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Add New Customer</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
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
</head>
<body>
<%@ include file="includes/sidebar.jspf" %>

<div class="main-content">
    <%@ include file="includes/navbar.jspf" %>

    <div class="content mt-4">
        <div class="content-container mx-auto">
            <h3 class="mb-3">Add New Customer</h3>
            <% String errorMessage = (String) request.getAttribute("errorMessage"); %>
            <% if (errorMessage != null && !errorMessage.isEmpty()) { %>
                <div class="alert alert-success alert-dismissible fade show" role="alert" id="myAlert">
                    <%= errorMessage %>
                    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                </div>
            <% } %>

            <form action="Customer?action=new" method="post" class="card card-body shadow-sm">
<%--                <div class="mb-3">--%>
<%--                    <label class="form-label">Account Number</label>--%>
<%--                    <input type="text" name="accountNumber" class="form-control" required>--%>
<%--                </div>--%>
                <div class="mb-3">
                    <label class="form-label">Name</label>
                    <input type="text" name="name" class="form-control" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">Address</label>
                    <input type="text" name="address" class="form-control" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">Telephone</label>
                    <input type="text" name="telephone" class="form-control" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">Email</label>
                    <input type="email" name="email" class="form-control" required>
                </div>
                <div class="d-flex gap-2">
                    <button type="submit" class="btn btn-primary">Add Customer</button>
                    <a href="<%= request.getContextPath() %>/Customer" class="btn btn-outline-secondary">Cancel</a>
                </div>
            </form>
        </div>
    </div>

    <%@ include file="includes/footer.jspf" %>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script>
    document.addEventListener('DOMContentLoaded', function () {
        var myAlert = document.getElementById('myAlert');
        if (myAlert) {
            setTimeout(function() {
                var bsAlert = bootstrap.Alert.getOrCreateInstance(myAlert);
                bsAlert.close();
            }, 3000);
        }
    });
    </script>
</body>
</html>