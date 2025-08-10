<%--
  Created by IntelliJ IDEA.
  User: nipun
  Date: 8/9/2025
  Time: 8:46 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.onlinebilling.business.User.model.User" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User List</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .container { max-width: 1000px; }
        code { font-size: 0.9em; }
    </style>
</head>
<body class="bg-light">
<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h3>Users</h3>
        <a href="<%= request.getContextPath() %>/User?action=new" class="btn btn-primary">+ New User</a>
    </div>

    <table class="table table-striped table-hover bg-white shadow-sm">
        <thead class="table-light">
            <tr>
                <th>Username</th>
                <th>Role</th>
                <th>Created By</th>
                <th>Created Date</th>
                <th class="text-end">Actions</th>
            </tr>
        </thead>
        <tbody>
        <%
            List<User> users = (List<User>) request.getAttribute("users");
            if (users != null && !users.isEmpty()) {
                for (User u : users) {
        %>
            <tr>
                <td><%= u.getUsername() %></td>
                <td><span class="badge bg-secondary"><%= u.getRole() %></span></td>
                <td><%= u.getCreatedBy() != null ? u.getCreatedBy() : "-" %></td>
                <td><%= u.getCreatedDate() != null ? u.getCreatedDate() : "-" %></td>
                <td class="text-end">
                    <!-- Edit wiring can be added later -->
                    <button class="btn btn-sm btn-danger" onclick="showDeleteModal('<%= u.getUsername() %>')">Delete</button>
                </td>
            </tr>
        <%
                }
            } else {
        %>
            <tr><td colspan="5" class="text-center text-muted">No users found.</td></tr>
        <%
            }
        %>
        </tbody>
    </table>
</div>

<!-- Confirm Modal -->
<div class="modal fade" id="confirmModal" tabindex="-1" aria-hidden="true">
  <div class="modal-dialog">
    <div class="modal-content">
      <div class="modal-header">
        <h5 class="modal-title">Confirm Delete</h5>
        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
      </div>
      <div class="modal-body" id="modalBody">Are you sure?</div>
      <div class="modal-footer">
        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
        <a id="confirmBtn" href="#" class="btn btn-danger">Delete</a>
      </div>
    </div>
  </div>
 </div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script>
    var contextPath = '<%= request.getContextPath() %>';
    var confirmModal = new bootstrap.Modal(document.getElementById('confirmModal'));
    var confirmBtn = document.getElementById('confirmBtn');
    var modalBody = document.getElementById('modalBody');

    function showDeleteModal(username) {
        modalBody.innerHTML = 'Do you want to delete user <strong>' + username + '</strong> ?';
        confirmBtn.href = contextPath + '/deleteUser?username=' + encodeURIComponent(username);
        confirmBtn.className = 'btn btn-danger';
        confirmModal.show();
    }
</script>
</body>
</html>
