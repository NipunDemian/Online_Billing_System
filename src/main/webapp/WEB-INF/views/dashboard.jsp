<%--
  Created by IntelliJ IDEA.
  User: nipun
  Date: 8/3/2025
  Time: 9:12 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Dashboard</title>
</head>
<body>
<h2>Welcome, <%= session.getAttribute("user") %>!</h2>
<a href="logout">Logout</a>
</body>
</html>
