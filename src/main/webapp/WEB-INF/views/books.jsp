<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.onlinebilling.business.inventory.dto.BookDTO" %>
<%@ page import="com.onlinebilling.business.inventory.dto.BookCategoryDTO" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Books</title>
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
        .content-container { max-width: 1100px; }
    </style>
</head>
<body class="bg-light">
<%@ include file="includes/sidebar.jspf" %>

<div class="main-content">
    <%@ include file="includes/navbar.jspf" %>

    <div class="content mt-4">
        <div class="content-container mx-auto">
            <div class="d-flex justify-content-between align-items-center mb-3">
                <h3>Books</h3>
                <button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#addModal">+ Add Book</button>
            </div>
            <%@ include file="includes/toast.jspf" %>

            <table class="table table-striped table-hover bg-white shadow-sm">
                <thead class="table-light">
                <tr>
                    <th style="width: 60px;">ID</th>
                    <th>Title</th>
                    <th>Author</th>
                    <th>Category</th>
                    <th style="width: 140px;">Quantity</th>
                    <th style="width: 150px;">Selling Price</th>
                    <th style="width: 220px;" class="text-center">Actions</th>
                </tr>
                </thead>
                <tbody>
                <%
                    List<BookDTO> books = (List<BookDTO>) request.getAttribute("books");
                    if (books != null && !books.isEmpty()) {
                        for (BookDTO b : books) {
                %>
                <tr>
                    <td><%= b.getId() %></td>
                    <td><%= b.getTitle() %></td>
                    <td><%= b.getAuthor() %></td>
                    <td><%= b.getCategoryName() %></td>
                    <td style="max-width: 140px;">
                        <input form="row-<%= b.getId() %>" type="number" class="form-control form-control-sm" name="quantity" min="0" value="<%= b.getQuantity() %>" />
                    </td>
                    <td style="max-width: 150px;">
                        <div class="input-group input-group-sm">
                            <span class="input-group-text">LKR</span>
                            <input form="row-<%= b.getId() %>" type="number" step="0.01" min="0" class="form-control" name="sellingPrice" value="<%= b.getSellingPrice() %>" />
                        </div>
                    </td>
                    <td class="text-center">
                        <form id="row-<%= b.getId() %>" method="post" action="<%= request.getContextPath() %>/Books" class="d-inline">
                            <input type="hidden" name="action" value="updateQtyPrice" />
                            <input type="hidden" name="id" value="<%= b.getId() %>" />
                            <button type="submit" class="btn btn-sm btn-outline-primary">Update</button>
                        </form>
                        <form method="post" action="<%= request.getContextPath() %>/Books" class="d-inline" onsubmit="return confirm('Are you sure you want to delete this book?');">
                            <input type="hidden" name="action" value="delete" />
                            <input type="hidden" name="id" value="<%= b.getId() %>" />
                            <button type="submit" class="btn btn-sm btn-outline-danger ms-2">Delete</button>
                        </form>
                    </td>
                </tr>
                <%
                        }
                    } else { %>
                <tr><td colspan="7" class="text-center text-muted">No books found.</td></tr>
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
            <form method="post" action="<%= request.getContextPath() %>/Books">
                <input type="hidden" name="action" value="add" />
                <div class="modal-header">
                    <h5 class="modal-title">Add Book</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    <div class="mb-3">
                        <label for="title" class="form-label">Title</label>
                        <input type="text" class="form-control" id="title" name="title" required>
                    </div>
                    <div class="mb-3">
                        <label for="author" class="form-label">Author</label>
                        <input type="text" class="form-control" id="author" name="author" required>
                    </div>
                    <div class="mb-3">
                        <label for="categoryId" class="form-label">Category</label>
                        <select id="categoryId" name="categoryId" class="form-select" required>
                            <option value="">-- Select Category --</option>
                            <%
                                List<BookCategoryDTO> cats = (List<BookCategoryDTO>) request.getAttribute("categories");
                                if (cats != null) {
                                    for (BookCategoryDTO c : cats) {
                            %>
                            <option value="<%= c.getId() %>"><%= c.getName() %></option>
                            <%
                                    }
                                }
                            %>
                        </select>
                    </div>
                    <div class="mb-3">
                        <label for="quantity" class="form-label">Quantity</label>
                        <input type="number" class="form-control" id="quantity" name="quantity" min="0" value="0" required>
                    </div>
                    <div class="mb-3">
                        <label for="unitCost" class="form-label">Unit Cost</label>
                        <div class="input-group">
                            <span class="input-group-text">LKR</span>
                            <input type="number" step="0.01" min="0" class="form-control" id="unitCost" name="unitCost" value="0.00" required>
                        </div>
                    </div>
                    <div class="mb-3">
                        <label for="sellingPrice" class="form-label">Selling Price</label>
                        <div class="input-group">
                            <span class="input-group-text">LKR</span>
                            <input type="number" step="0.01" min="0" class="form-control" id="sellingPrice" name="sellingPrice" value="0.00" required>
                        </div>
                    </div>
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
</body>
</html>
