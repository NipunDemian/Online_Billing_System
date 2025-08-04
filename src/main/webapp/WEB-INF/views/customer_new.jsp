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
    <link rel="stylesheet" href="styles/bootstrap.min.css" />
</head>
<body>
<div class="container mt-5">
    <h2>Add New Customer</h2>
    <form action="customer" method="post">
        <!-- Hidden field to specify action -->
        <input type="hidden" name="action" value="add" />

        <div class="mb-3">
            <label for="accountNumber" class="form-label">Account Number</label>
            <input type="text" class="form-control" id="accountNumber" name="accountNumber" required>
        </div>

        <div class="mb-3">
            <label for="name" class="form-label">Customer Name</label>
            <input type="text" class="form-control" id="name" name="name" required>
        </div>

        <div class="mb-3">
            <label for="address" class="form-label">Address</label>
            <input type="text" class="form-control" id="address" name="address" required>
        </div>

        <div class="mb-3">
            <label for="telephone" class="form-label">Telephone</label>
            <input type="text" class="form-control" id="telephone" name="telephone" required>
        </div>

        <div class="mb-3">
            <label for="units" class="form-label">Units Consumed</label>
            <input type="number" class="form-control" id="units" name="unitsConsumed" required>
        </div>

        <button type="submit" class="btn btn-primary">Add Customer</button>
    </form>
</div>
</body>
</html>


