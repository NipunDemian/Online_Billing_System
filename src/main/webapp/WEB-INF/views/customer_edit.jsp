<%--
  Created by IntelliJ IDEA.
  User: nipun
  Date: 8/9/2025
  Time: 8:00 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Customer</title>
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
<body class="bg-light">
<%@ include file="includes/sidebar.jspf" %>

<div class="main-content">
    <%@ include file="includes/navbar.jspf" %>

    <div class="content mt-4">
        <div class="content-container mx-auto">
            <div class="d-flex justify-content-between align-items-center mb-3">
                <h3>Edit Customer</h3>
            </div>
            <%@ include file="includes/toast.jspf" %>

            <form action="Customer?action=edit" method="post" class="card card-body shadow-sm needs-validation" novalidate>
                <div class="mb-3">
                    <label class="form-label">Account Number</label>
                    <input type="text" name="accountNumber" value="${customer.accountNumber}" class="form-control" readonly>
                </div>
                <div class="mb-3">
                    <label class="form-label">Name</label>
                    <input type="text" name="name" value="${customer.name}" class="form-control" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">Address</label>
                    <input type="text" name="address" value="${customer.address}" class="form-control" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">Telephone</label>
                    <input type="tel" name="telephone" value="${customer.telephone}" class="form-control" 
                           inputmode="numeric" pattern="^[0-9]{10}$" minlength="10" maxlength="10" required
                           placeholder="e.g. 0712345678">
                    <div class="invalid-feedback">Please enter a valid 10-digit contact number (digits only).</div>
                </div>
                <div class="mb-3">
                    <label class="form-label">Email</label>
                    <input type="email" name="email" value="${customer.email}" class="form-control" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">Units Consumed</label>
                    <input type="number" name="unitsConsumed" value="${customer.unitsConsumed}" class="form-control" required>
                </div>
                <div class="d-flex gap-2">
                    <button type="submit" class="btn btn-primary">Save Changes</button>
                    <a href="<%= request.getContextPath() %>/Customer" class="btn btn-outline-secondary">Cancel</a>
                </div>
            </form>
        </div>
    </div>

    <%@ include file="includes/footer.jspf" %>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script>
// Bootstrap client-side validation
(function() {
  'use strict';
  const form = document.querySelector('form.needs-validation');
  if (form) {
    form.addEventListener('submit', function (event) {
      if (!form.checkValidity()) {
        event.preventDefault();
        event.stopPropagation();
      }
      form.classList.add('was-validated');
    }, false);
  }
})();
</script>
</body>
</html>
