<%--
  Created by IntelliJ IDEA.
  User: nipun
  Date: 8/9/2025
  Time: 8:00 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Edit Customer</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-5">
    <h2>Edit Customer</h2>
    <form action="Customer?action=edit" method="post">
        <div class="form-group">
            <label>Account Number</label>
            <!-- Read-only: Account number serves as identifier -->
            <input type="text" name="accountNumber" value="${customer.accountNumber}" class="form-control" readonly>
        </div>
        <div class="form-group">
            <label>Name</label>
            <input type="text" name="name" value="${customer.name}" class="form-control" required>
        </div>
        <div class="form-group">
            <label>Address</label>
            <input type="text" name="address" value="${customer.address}" class="form-control" required>
        </div>
        <div class="form-group">
            <label>Telephone</label>
            <input type="text" name="telephone" value="${customer.telephone}" class="form-control" required>
        </div>
        <div class="form-group">
            <label>Email</label>
            <input type="email" name="email" value="${customer.email}" class="form-control" required>
        </div>
        <div class="form-group">
            <label>Units Consumed</label>
            <input type="number" name="unitsConsumed" value="${customer.unitsConsumed}" class="form-control" required>
        </div>
        <button type="submit" class="btn btn-primary">Save Change</button>
    </form>

</div>
</body>
</html>
