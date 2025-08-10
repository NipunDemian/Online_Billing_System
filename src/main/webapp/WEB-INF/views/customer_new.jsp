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
    <c:if test="${not empty errorMessage}">
<%--    <div class="alert alert-danger d-flex align-items-center alert-dismissible fade show" role="alert">--%>
<%--        <svg class="bi flex-shrink-0 me-2" width="24" height="24" role="img" aria-label="Danger:"><use xlink:href="#exclamation-triangle-fill"/></svg>--%>
<%--        <div>--%>
<%--               --%>
<%--                    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>--%>
<%--        </div>--%>
<%--    </div>--%>
        <div class="alert alert-success alert-dismissible fade show" role="alert" id="myAlert">
                ${errorMessage}
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
    </c:if>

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
            <input type="text" name="telephone" class="form-control" required>

        </div>
        <div class="form-group">
            <label>Email</label>
            <input type="email" name="email" class="form-control" required>
        </div>
        <button type="submit" class="btn btn-primary">Add Customer</button>
    </form>

</div>
</body>
</html>


<script>
    document.addEventListener('DOMContentLoaded', function () {
        var myAlert = document.getElementById('myAlert');
        if (myAlert) {
            setTimeout(function() {
                var bsAlert = bootstrap.Alert.getOrCreateInstance(myAlert);
                bsAlert.close();
            }, 3000); // 3000 milliseconds = 3 seconds
        }
    });
</script>