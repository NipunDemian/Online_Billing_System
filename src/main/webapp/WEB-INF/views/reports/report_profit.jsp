<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Profitability by Item Report</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>.main-content{margin-left:250px}</style>
</head>
<body>
<jsp:include page="/WEB-INF/views/includes/sidebar.jspf" />
<div class="container-fluid main-content py-4">
    <h3 class="mb-3">Profitability by Item</h3>
    <form class="row g-3" method="get" action="Reports">
        <input type="hidden" name="view" value="profit" />
        <div class="col-sm-3">
            <label class="form-label">From</label>
            <input name="from" type="date" class="form-control" value="${from}" required onchange="this.form.submit()">
        </div>
        <div class="col-sm-3">
            <label class="form-label">To</label>
            <input name="to" type="date" class="form-control" value="${to}" required onchange="this.form.submit()">
        </div>
        <div class="col-sm-6 d-flex align-items-end">
            <a class="btn btn-primary me-2" href="ReportsExport?type=profit&from=${from}&to=${to}">Export CSV</a>
            <a class="btn btn-outline-secondary me-2" href="Reports?view=item&from=${from}&to=${to}">Sales by Item</a>
            <a class="btn btn-outline-secondary" href="Reports?view=summary&from=${from}&to=${to}">Summary</a>
        </div>
    </form>
    <div class="mt-3 text-muted">Download CSV for revenue, cost, profit and margin per book.</div>

    <% if (request.getAttribute("reportError") != null) { %>
        <div class="alert alert-danger mt-3"><%= request.getAttribute("reportError") %></div>
    <% } %>

    <% java.util.List javaRows = (java.util.List) request.getAttribute("rows"); %>
    <% if (javaRows != null) { %>
        <div class="table-responsive mt-3">
            <table class="table table-striped table-bordered align-middle">
                <thead class="table-light">
                    <tr>
                        <th>Book ID</th>
                        <th>Title</th>
                        <th class="text-end">Qty</th>
                        <th class="text-end">Revenue</th>
                        <th class="text-end">Cost</th>
                        <th class="text-end">Profit</th>
                    </tr>
                </thead>
                <tbody>
                <% for (Object o : javaRows) {
                       java.util.Map row = (java.util.Map) o; %>
                    <tr>
                        <td><%= row.get("book_id") %></td>
                        <td><%= row.get("title") %></td>
                        <td class="text-end"><%= row.get("qty") %></td>
                        <td class="text-end"><%= row.get("revenue") %></td>
                        <td class="text-end"><%= row.get("cost") %></td>
                        <td class="text-end"><%= row.get("profit") %></td>
                    </tr>
                <% } %>
                </tbody>
            </table>
        </div>
    <% } %>
</div>
</body>
</html>
