<%-- Sales Page --%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.onlinebilling.business.sales.model.Cart" %>
<%@ page import="com.onlinebilling.business.sales.model.CartItem" %>
<%@ page import="com.onlinebilling.business.customer.model.Customer" %>
<html>
<head>
    <title>Sales</title>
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
        .toast-container { position: fixed; top: 1rem; right: 1rem; z-index: 1080; }
    </style>
</head>
<body>
<%@ include file="includes/sidebar.jspf" %>
<div class="main-content">
    <%@ include file="includes/navbar.jspf" %>

    <div class="content mt-4">
        <div class="content-container mx-auto">
            <h3 class="mb-3">Sales</h3>
            <%@ include file="includes/toast.jspf" %>

            <div class="row g-3">
                <div class="col-lg-4" id="customer-section">
                    <div class="card shadow-sm">
                        <div class="card-body">
                            <h5 class="card-title">Customer</h5>
                            <form method="post" action="Sales">
                                <input type="hidden" name="action" value="searchCustomer" />
                                <div class="mb-2">
                                    <label class="form-label">Phone or Email</label>
                                    <input type="text" name="query" class="form-control" required />
                                </div>
                                <button class="btn btn-primary w-100" type="submit">Search</button>
                            </form>
                            <hr/>
                            <div class="small text-muted">Don't have a customer yet? Register using the customer form.</div>
                            <a class="btn btn-outline-secondary w-100 mt-2" href="Customer?action=new">Go to Customer Registration</a>
                            <hr/>
                            <div>
                                <% Customer sc = (Customer) session.getAttribute("saleCustomer"); %>
                                <% if (sc != null) { %>
                                    <div class="alert alert-info">
                                        <strong>Selected:</strong> <%= sc.getName() %><br/>
                                        <small><%= sc.getTelephone() != null ? sc.getTelephone() : "" %> <%= sc.getEmail() != null ? (" | "+sc.getEmail()) : "" %></small>
                                    </div>
                                <% } else { %>
                                    <div class="text-muted">No customer selected.</div>
                                <% } %>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="col-lg-8">
                    <div class="card shadow-sm mb-3">
                        <div class="card-body">
                            <h5 class="card-title">Add Item</h5>
                            <form method="post" action="Sales" class="row g-2 align-items-end">
                                <input type="hidden" name="action" value="addItem" />
                                <div class="col-md-6">
                                    <label class="form-label">Book ID</label>
                                    <input type="number" name="bookId" class="form-control" min="1" required />
                                </div>
                                <div class="col-md-4">
                                    <label class="form-label">Quantity</label>
                                    <input type="number" name="quantity" class="form-control" min="1" value="1" required />
                                </div>
                                <div class="col-md-2 d-grid">
                                    <button class="btn btn-success" type="submit">Add</button>
                                </div>
                                <div class="form-text">Tip: later we can add book search by title/author.</div>
                            </form>
                        </div>
                    </div>

                    <div class="card shadow-sm">
                        <div class="card-body">
                            <h5 class="card-title">Cart</h5>
                            <div class="table-responsive">
                                <table class="table table-sm align-middle">
                                    <thead>
                                    <tr>
                                        <th>ID</th>
                                        <th>Title</th>
                                        <th class="text-end">Unit Price</th>
                                        <th class="text-center">Qty</th>
                                        <th class="text-end">Line Total</th>
                                        <th></th>
                                    </tr>
                                    </thead>
                                    <tbody>
                                    <% Cart cart = (Cart) request.getAttribute("cart"); %>
                                    <% if (cart != null && cart.getItems() != null && !cart.getItems().isEmpty()) { %>
                                        <% for (CartItem it : cart.getItems()) { %>
                                            <tr>
                                                <td><%= it.getBookId() %></td>
                                                <td><%= it.getTitle() %></td>
                                                <td class="text-end">LKR <%= String.format("%.2f", it.getUnitPrice()) %></td>
                                                <td class="text-center">
                                                    <form method="post" action="Sales" class="d-inline-flex">
                                                        <input type="hidden" name="action" value="updateQty" />
                                                        <input type="hidden" name="bookId" value="<%= it.getBookId() %>" />
                                                        <input type="number" name="quantity" min="0" class="form-control form-control-sm me-2" value="<%= it.getQuantity() %>" style="width:90px" />
                                                        <button class="btn btn-sm btn-outline-primary" type="submit">Update</button>
                                                    </form>
                                                </td>
                                                <td class="text-end">LKR <%= String.format("%.2f", it.getLineTotal()) %></td>
                                                <td>
                                                    <form method="post" action="Sales">
                                                        <input type="hidden" name="action" value="removeItem" />
                                                        <input type="hidden" name="bookId" value="<%= it.getBookId() %>" />
                                                        <button class="btn btn-sm btn-outline-danger" type="submit">Remove</button>
                                                    </form>
                                                </td>
                                            </tr>
                                        <% } %>
                                    <% } else { %>
                                        <tr><td colspan="6" class="text-center text-muted">No items in cart.</td></tr>
                                    <% } %>
                                    </tbody>
                                    <tfoot>
                                    <tr>
                                        <th colspan="4" class="text-end">Total</th>
                                        <th class="text-end">LKR <%= (cart!=null) ? String.format("%.2f", cart.getTotal()) : "0.00" %></th>
                                        <th></th>
                                    </tr>
                                    </tfoot>
                                </table>
                            </div>
                            <div class="d-flex justify-content-end">
                                <form method="post" action="Sales">
                                    <input type="hidden" name="action" value="checkout" />
                                    <button class="btn btn-primary" type="submit">Checkout & Print</button>
                                </form>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <%@ include file="includes/footer.jspf" %>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script></script>
</body>
</html>
