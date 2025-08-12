<%-- Bill Print View --%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.onlinebilling.business.sales.model.Cart" %>
<%@ page import="com.onlinebilling.business.sales.model.CartItem" %>
<%@ page import="com.onlinebilling.business.customer.model.Customer" %>
<html>
<head>
    <title>Bill</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        .bill-container { max-width: 800px; margin: 20px auto; }
        @media print {
            .no-print { display: none !important; }
            body { margin: 0; }
        }
    </style>
</head>
<body>
<div class="bill-container">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h4>Pahana Edu - Bill</h4>
        <button class="btn btn-secondary no-print" onclick="window.print()">Print</button>
    </div>

    <div class="card shadow-sm mb-3">
        <div class="card-body">
            <div class="row">
                <div class="col-md-6">
                    <div><strong>Bill No:</strong> #<%= request.getAttribute("orderId") %></div>
                    <div><strong>Date:</strong> <%= new java.util.Date() %></div>
                </div>
                <div class="col-md-6">
                    <% Customer c = (Customer) request.getAttribute("billCustomer"); %>
                    <% if (c != null) { %>
                        <div><strong>Customer:</strong> <%= c.getName() %></div>
                        <div><strong>Contact:</strong> <%= c.getTelephone() %> <%= (c.getEmail()!=null?" | "+c.getEmail():"") %></div>
                        <div><strong>Account No:</strong> <%= c.getAccountNumber() %></div>
                    <% } %>
                </div>
            </div>
        </div>
    </div>

    <div class="card shadow-sm">
        <div class="card-body">
            <table class="table table-sm">
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Title</th>
                    <th class="text-end">Unit Price</th>
                    <th class="text-center">Qty</th>
                    <th class="text-end">Line Total</th>
                </tr>
                </thead>
                <tbody>
                <% Cart billCart = (Cart) request.getAttribute("billCart"); %>
                <% if (billCart != null && billCart.getItems() != null) { %>
                    <% for (CartItem it : billCart.getItems()) { %>
                        <tr>
                            <td><%= it.getBookId() %></td>
                            <td><%= it.getTitle() %></td>
                            <td class="text-end">LKR <%= String.format("%.2f", it.getUnitPrice()) %></td>
                            <td class="text-center"><%= it.getQuantity() %></td>
                            <td class="text-end">LKR <%= String.format("%.2f", it.getLineTotal()) %></td>
                        </tr>
                    <% } %>
                <% } %>
                </tbody>
                <tfoot>
                <tr>
                    <th colspan="4" class="text-end">Total</th>
                    <th class="text-end">LKR <%= String.format("%.2f", (Double)request.getAttribute("orderTotal")) %></th>
                </tr>
                </tfoot>
            </table>
        </div>
    </div>
</div>
</body>
</html>
