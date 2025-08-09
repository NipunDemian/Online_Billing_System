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
</head>
<body>
<div class="container mt-5">
    <h2>Add New Customer</h2>
    <form action="Customer?action=new" method="post">
        <div class="form-group">
            <label>Account Number</label>
            <input type="text" name="accountNumber" class="form-control" required>
        </div>
        <div class="form-group">
            <label>Name</label>
            <input type="text" name="name" class="form-control" required>
        </div>
        <div class="form-group">
            <label>Address</label>
            <input type="text" name="address" class="form-control" required>
        </div>
        <div class="form-group">
            <label>Telephone</label>
            <input type="text" name="telephone" class="form-control" pattern="\d{10}" title="Enter 10 digit phone number" required>
<%--            <c:if test="${not empty errorMessage}">--%>
<%--                <div class="alert alert-danger">${errorMessage}</div>--%>
<%--            </c:if>--%>

        </div>
        <div class="form-group">
            <label>Units Consumed</label>
            <input type="number" name="unitsConsumed" class="form-control" required>
        </div>
        <button type="submit" class="btn btn-primary">Add Customer</button>
    </form>

</div>
</body>
</html>


