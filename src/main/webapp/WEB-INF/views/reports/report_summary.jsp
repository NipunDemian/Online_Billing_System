<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Sales Summary Report</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>.main-content{margin-left:250px}</style>
</head>
<body>
<jsp:include page="/WEB-INF/views/includes/sidebar.jspf" />
<div class="container-fluid main-content py-4">
    <h3 class="mb-3">Sales Summary</h3>
    <form class="row g-3" method="get" action="Reports">
        <input type="hidden" name="view" value="summary" />
        <div class="col-sm-3">
            <label class="form-label">From</label>
            <input name="from" type="date" class="form-control" value="${from}" required onchange="this.form.submit()">
        </div>
        <div class="col-sm-3">
            <label class="form-label">To</label>
            <input name="to" type="date" class="form-control" value="${to}" required onchange="this.form.submit()">
        </div>
        <div class="col-sm-6 d-flex align-items-end">
            <a class="btn btn-primary me-2" href="ReportsExport?type=summary&from=${from}&to=${to}">Export CSV</a>
            <a class="btn btn-outline-secondary" href="Reports?view=item&from=${from}&to=${to}">Sales by Item</a>
        </div>
    </form>
    <div class="mt-3 text-muted">Download the CSV to view totals: orders, units, revenue, average order value. Summary below reflects the selected date range.</div>

    <% if (request.getAttribute("reportError") != null) { %>
        <div class="alert alert-danger mt-3"><%= request.getAttribute("reportError") %></div>
    <% } %>

    <% java.util.Map summary = (java.util.Map) request.getAttribute("summary"); %>
    <% if (summary != null) { %>
        <div class="row row-cols-1 row-cols-md-4 g-3 mt-3">
            <div class="col">
                <div class="card border-primary">
                    <div class="card-body">
                        <div class="text-muted">Orders</div>
                        <div class="fs-4 fw-bold"><%= summary.get("orders") %></div>
                    </div>
                </div>
            </div>
            <div class="col">
                <div class="card border-info">
                    <div class="card-body">
                        <div class="text-muted">Units</div>
                        <div class="fs-4 fw-bold"><%= summary.get("units") %></div>
                    </div>
                </div>
            </div>
            <div class="col">
                <div class="card border-success">
                    <div class="card-body">
                        <div class="text-muted">Revenue</div>
                        <div class="fs-4 fw-bold"><%= summary.get("revenue") %></div>
                    </div>
                </div>
            </div>
            <div class="col">
                <div class="card border-warning">
                    <div class="card-body">
                        <div class="text-muted">Avg Order Value</div>
                        <div class="fs-4 fw-bold"><%= summary.get("avg_order_value") %></div>
                    </div>
                </div>
            </div>
        </div>
    <% } %>
</div>
</body>
</html>
