<%@ page import="com.onlinebilling.business.customer.model.Customer" %>
<%@ page import="java.util.List" %>
<%@ page import="com.onlinebilling.persistance.dao.CustomerDAO" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Customer List</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        body { display: flex; min-height: 100vh; flex-direction: column; }
        .sidebar { height: 100vh; position: fixed; top: 0; left: 0; width: 250px; background-color: #343a40; padding-top: 20px; color: white; }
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
<body>
<%@ include file="includes/sidebar.jspf" %>

<div class="main-content">
    <%@ include file="includes/navbar.jspf" %>

    <div class="content mt-4">
        <div class="content-container mx-auto">
            <div class="d-flex justify-content-between align-items-center mb-3">
                <h3>Customer List</h3>
            </div>
            <%@ include file="includes/toast.jspf" %>
            <table class="table table-striped table-hover bg-white shadow-sm">
                <thead class="table-light">
                <tr>
                    <th>Account Number</th>
                    <th>Name</th>
                    <th>Address</th>
                    <th>Telephone</th>
                    <th>Email</th>
                    <th>Units Consumed</th>
                    <th>Actions</th>
                </tr>
                </thead>
                <tbody>
                <%
                    List<Customer> customers = CustomerDAO.getInstance().getAllCustomers();
                    for (Customer c : customers) {
                %>
                <tr>
                    <td><%= c.getAccountNumber() %></td>
                    <td><%= c.getName() %></td>
                    <td><%= c.getAddress() %></td>
                    <td><%= c.getTelephone() %></td>
                    <td><%= c.getEmail() %></td>
                    <td><%= c.getUnitsConsumed() %></td>
                    <td>
                        <button class="btn btn-warning btn-sm"
                                onclick="showEditModal('<%= c.getAccountNumber() %>', '<%= c.getName() %>')">
                            Edit
                        </button>
                        <button class="btn btn-danger btn-sm"
                                onclick="showDeleteModal('<%= c.getAccountNumber() %>', '<%= c.getName() %>')">
                            Delete
                        </button>
                    </td>
                </tr>
                <% } %>
                </tbody>
            </table>
        </div>
    </div>

    <%@ include file="includes/footer.jspf" %>
</div>

<!-- Modal -->
<div class="modal fade" id="confirmModal" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title">Confirm Action</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
            </div>
            <div class="modal-body" id="modalBody">
                <!-- Will be filled by JS -->
            </div>
            <div class="modal-footer">
                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                <a id="confirmBtn" class="btn btn-primary">Confirm</a>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script>
    const contextPath = '<%= request.getContextPath() %>';
    let confirmModal = new bootstrap.Modal(document.getElementById('confirmModal'));
    let confirmBtn = document.getElementById('confirmBtn');
    let modalBody = document.getElementById('modalBody');

    function showEditModal(accountNumber, name) {
        modalBody.innerHTML = 'Do you want to edit customer <strong>' + name + '</strong> (Account: <code>' + accountNumber + '</code>)?';
        // Route through servlet so it can forward to the JSP and preload data
        confirmBtn.href = contextPath + '/Customer?action=edit&accountNumber=' + encodeURIComponent(accountNumber);
        confirmBtn.className = "btn btn-warning";
        confirmModal.show();
    }

    function showDeleteModal(accountNumber, name) {
        modalBody.innerHTML = 'Do you want to delete customer <strong>' + name + '</strong> (Account: <code>' + accountNumber + '</code>)?';
        // Update parameter to pass account number; adjust target endpoint as per your delete handler
        confirmBtn.href = contextPath + '/deleteCustomer?accountNumber=' + encodeURIComponent(accountNumber);
        confirmBtn.className = "btn btn-danger";
        confirmModal.show();
    }
</script>
</body>
</html>
