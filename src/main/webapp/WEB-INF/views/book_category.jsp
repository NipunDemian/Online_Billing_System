<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.onlinebilling.business.inventory.dto.BookCategoryDTO" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Book Categories</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .container { max-width: 900px; }
    </style>
</head>
<body class="bg-light">
<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h3>Book Categories</h3>
        <button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#addModal">+ New Book Category</button>
    </div>

    <%
        String error = (String) request.getAttribute("error");
        if (error != null) {
    %>
    <div class="alert alert-danger"><%= error %></div>
    <% } %>

    <table class="table table-striped table-hover bg-white shadow-sm">
        <thead class="table-light">
        <tr>
            <th style="width: 80px;">ID</th>
            <th>Category Name</th>
        </tr>
        </thead>
        <tbody>
        <%
            List<BookCategoryDTO> categories = (List<BookCategoryDTO>) request.getAttribute("categories");
            if (categories != null && !categories.isEmpty()) {
                for (BookCategoryDTO c : categories) {
        %>
        <tr>
            <td><%= c.getId() %></td>
            <td><%= c.getName() %></td>
        </tr>
        <%
                }
            } else { %>
        <tr><td colspan="2" class="text-center text-muted">No categories found.</td></tr>
        <% } %>
        </tbody>
    </table>
</div>

<!-- Add Modal -->
<div class="modal fade" id="addModal" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <form method="post" action="<%= request.getContextPath() %>/BookCategory?action=add" onsubmit="return validateForm()">
                <div class="modal-header">
                    <h5 class="modal-title">Add Book Category</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    <div class="mb-3">
                        <label for="categoryName" class="form-label">Category Name</label>
                        <input type="text" class="form-control" id="categoryName" name="name" required>
                        <div class="form-text">Name must be unique.</div>
                    </div>
                    <div id="clientError" class="alert alert-danger d-none"></div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                    <button type="submit" class="btn btn-primary">Add</button>
                </div>
            </form>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script>
    function validateForm() {
        var inp = document.getElementById('categoryName');
        var err = document.getElementById('clientError');
        var v = (inp.value || '').trim();
        if (v.length === 0) {
            err.textContent = 'Category name is required';
            err.classList.remove('d-none');
            return false;
        }
        if (v.length < 2) {
            err.textContent = 'Category name must be at least 2 characters';
            err.classList.remove('d-none');
            return false;
        }
        err.classList.add('d-none');
        return true;
    }
</script>
</body>
</html>
