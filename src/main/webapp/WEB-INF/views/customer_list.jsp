<%@ page import="com.onlinebilling.business.customer.model.Customer" %>
<%@ page import="java.util.List" %>
<%@ page import="com.onlinebilling.persistance.dao.CustomerDAO" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Customer List</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-5">
    <h2>Customer List</h2>
    <table class="table table-bordered table-striped mt-4">
        <thead class="table-dark">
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
