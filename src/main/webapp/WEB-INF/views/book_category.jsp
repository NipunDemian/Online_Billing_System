<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.onlinebilling.business.bookcategory.dto.BookCategoryDTO" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Book Categories</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { display: flex; min-height: 100vh; flex-direction: column; }
        .sidebar {
            height: 100vh; position: fixed; top: 0; left: 0; width: 250px;
            background-color: #343a40; padding-top: 20px; color: white;
        }
        .sidebar a { color: white; padding: 10px 20px; display: block; text-decoration: none; }
        .sidebar a:hover { background-color: #495057; }
        .submenu { padding-left: 30px; display: none; }
        .menu:hover .submenu { display: block; }
        .main-content { margin-left: 250px; padding: 20px; flex: 1; }
        .header { background-color: #f8f9fa; padding: 10px 20px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #dee2e6; }
        .footer { background-color: #f8f9fa; padding: 10px; text-align: center; border-top: 1px solid #dee2e6; }
        .content-container { max-width: 1000px; }
    </style>
</head>
<body class="bg-light">
<%@ include file="includes/sidebar.jspf" %>

<div class="main-content">
    <%@ include file="includes/navbar.jspf" %>

    <div class="content mt-4">
        <div class="content-container mx-auto">
            <div class="d-flex justify-content-between align-items-center mb-3">
                <h3>Book Categories</h3>
                <button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#addModal">+ New Book Category</button>
            </div>
            <%@ include file="includes/toast.jspf" %>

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
                    <th style="width: 220px;">Actions</th>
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
                    <td>
                        <button type="button" class="btn btn-sm btn-outline-secondary me-2"
                                data-bs-toggle="modal"
                                data-bs-target="#editModal"
                                data-id="<%= c.getId() %>"
                                data-name="<%= c.getName().replace("\"","&quot;") %>">
                            Edit
                        </button>
                        <form method="post" action="<%= request.getContextPath() %>/BookCategory" class="d-inline"
                              onsubmit="return confirm('Are you sure you want to delete this category?');">
                            <input type="hidden" name="action" value="delete" />
                            <input type="hidden" name="id" value="<%= c.getId() %>" />
                            <button type="submit" class="btn btn-sm btn-outline-danger">Delete</button>
                        </form>
                    </td>
                </tr>
                <%
                        }
                    } else { %>
                <tr><td colspan="3" class="text-center text-muted">No categories found.</td></tr>
                <% } %>
                </tbody>
            </table>
        </div>
    </div>

    <%@ include file="includes/footer.jspf" %>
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

<!-- Edit Modal -->
<div class="modal fade" id="editModal" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <form method="post" action="<%= request.getContextPath() %>/BookCategory">
                <input type="hidden" name="action" value="update" />
                <input type="hidden" name="id" id="editId" />
                <div class="modal-header">
                    <h5 class="modal-title">Edit Book Category</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    <div class="mb-3">
                        <label for="editName" class="form-label">Category Name</label>
                        <input type="text" class="form-control" id="editName" name="name" required>
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                    <button type="submit" class="btn btn-primary">Save Changes</button>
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

    // Populate Edit modal with selected row values
    const editModal = document.getElementById('editModal');
    if (editModal) {
        editModal.addEventListener('show.bs.modal', function (event) {
            const button = event.relatedTarget;
            const id = button.getAttribute('data-id');
            const name = button.getAttribute('data-name');
            document.getElementById('editId').value = id;
            document.getElementById('editName').value = name;
        });
    }
</script>
</body>
</html>
