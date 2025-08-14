<%-- Bill Print View --%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.onlinebilling.business.sales.model.Cart" %>
<%@ page import="com.onlinebilling.business.sales.model.CartItem" %>
<%@ page import="com.onlinebilling.business.customer.model.Customer" %>
<html>
<head>
    <title>Invoice</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        body { background: #f6f7fb; }
        .bill-container { max-width: 900px; margin: 30px auto; }
        .brand { font-weight: 700; letter-spacing: .5px; }
        .invoice-card { border: 1px solid #e5e7eb; }
        .table thead th { background: #f1f3f9; border-bottom: 1px solid #e5e7eb; }
        .totals-row th, .totals-row td { border-top: 2px solid #e5e7eb; }
        .meta { font-size: 0.95rem; }
        .badge-soft { background: #eef2ff; color: #3b82f6; border: 1px solid #dbeafe; }
        @media print {
            .no-print { display: none !important; }
            body { background: #fff; margin: 0; }
            .invoice-card { box-shadow: none !important; }
        }
    </style>
    <script>
        function printNow(){ window.print(); }
    </script>
    </head>
<body>
<div class="bill-container">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <div>
            <h2 class="brand mb-0">Pahana Edu</h2>
            <div class="text-muted">Books & Stationery</div>
            <div class="text-muted">123, Main Street, City</div>
            <div class="text-muted">Hotline: 011-1234567</div>
        </div>
        <div class="text-end">
            <button class="btn btn-primary no-print" onclick="printNow()">Print Invoice</button>
            <div class="mt-2"><span class="badge badge-soft px-3 py-2">Paid</span></div>
        </div>
    </div>

    <div class="card invoice-card shadow-sm mb-3">
        <div class="card-body">
            <div class="row">
                <div class="col-md-6">
                    <div class="meta"><strong>Invoice No:</strong> #<%= request.getAttribute("orderId") %></div>
                    <div class="meta"><strong>Date:</strong> <%= new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm").format(new java.util.Date()) %></div>
                </div>
                <div class="col-md-6">
                    <% Customer c = (Customer) request.getAttribute("billCustomer"); %>
                    <% if (c != null) { %>
                        <div class="meta"><strong>Billed To:</strong> <%= c.getName() %></div>
                        <div class="meta"><strong>Account No:</strong> <%= c.getAccountNumber() %></div>
                        <div class="meta"><strong>Contact:</strong> <%= c.getTelephone() %> <%= (c.getEmail()!=null?" | "+c.getEmail():"") %></div>
                        <div class="meta"><strong>Address:</strong> <%= c.getAddress() %></div>
                    <% } %>
                </div>
            </div>
        </div>
    </div>

    <div class="card invoice-card shadow-sm">
        <div class="card-body">
            <table class="table table-bordered table-striped align-middle">
                <thead>
                <tr>
                    <th style="width: 70px;">ID</th>
                    <th>Item Description</th>
                    <th class="text-end" style="width: 140px;">Unit Price (LKR)</th>
                    <th class="text-center" style="width: 100px;">Qty</th>
                    <th class="text-end" style="width: 160px;">Line Total (LKR)</th>
                </tr>
                </thead>
                <tbody>
                <% Cart billCart = (Cart) request.getAttribute("billCart"); %>
                <% if (billCart != null && billCart.getItems() != null && !billCart.getItems().isEmpty()) { %>
                    <% for (CartItem it : billCart.getItems()) { %>
                        <tr>
                            <td><%= it.getBookId() %></td>
                            <td><%= it.getTitle() %></td>
                            <td class="text-end"><%= String.format("%,.2f", it.getUnitPrice()) %></td>
                            <td class="text-center"><%= it.getQuantity() %></td>
                            <td class="text-end"><%= String.format("%,.2f", it.getLineTotal()) %></td>
                        </tr>
                    <% } %>
                <% } else { %>
                    <tr>
                        <td colspan="5" class="text-center text-muted">No items</td>
                    </tr>
                <% } %>
                </tbody>
                <tfoot>
                <tr class="totals-row">
                    <th colspan="4" class="text-end">Grand Total</th>
                    <th class="text-end">LKR <%= String.format("%,.2f", (Double)request.getAttribute("orderTotal")) %></th>
                </tr>
                </tfoot>
            </table>
            <div class="mt-3 text-muted small">Prices include applicable taxes. Goods once sold will not be refunded.</div>
        </div>
    </div>

    <div class="text-center text-muted mt-4">
        Thank you for your purchase!
    </div>
</div>
</body>
</html>
