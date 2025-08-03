<%--
  Created by IntelliJ IDEA.
  User: nipun
  Date: 8/3/2025
  Time: 7:57 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Add Customer</title></head>
<body>
<h2>Add New Customer</h2>

<form method="post" action="add-customer">
    Account Number: <input type="text" name="accountNumber" required><br>
    Name: <input type="text" name="name" required><br>
    Address: <input type="text" name="address" required><br>
    Telephone: <input type="text" name="telephone" pattern="\\d{10}" required><br>
    Units Consumed: <input type="number" name="unitsConsumed" min="0" required><br>
    <input type="submit" value="Add Customer">
</form>

<% if (request.getAttribute("error") != null) { %>
<p style="color:red;"><%= request.getAttribute("error") %></p>
<% } %>
</body>
</html>

