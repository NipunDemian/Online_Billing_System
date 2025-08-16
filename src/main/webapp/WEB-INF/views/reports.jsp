<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Reports</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        .main-content { margin-left: 250px; }
    </style>
</head>
<body>
<jsp:include page="/WEB-INF/views/includes/sidebar.jspf" />
<jsp:include page="/WEB-INF/views/includes/navbar.jspf" />
<div class="container-fluid main-content py-4">
    <div class="d-flex align-items-center justify-content-between mb-3">
        <h3 class="mb-0">Reports</h3>
    </div>

    <div class="card shadow-sm mb-4">
        <div class="card-body">
            <form id="filters" class="row g-3" onsubmit="return false;">
                <div class="col-sm-3">
                    <label class="form-label">From</label>
                    <input id="from" name="from" type="date" class="form-control" value="${from}" required>
                </div>
                <div class="col-sm-3">
                    <label class="form-label">To</label>
                    <input id="to" name="to" type="date" class="form-control" value="${to}" required>
                </div>
                <div class="col-sm-6 d-flex align-items-end gap-2">
                    <button class="btn btn-outline-secondary" onclick="presetDays(0)">Today</button>
                    <button class="btn btn-outline-secondary" onclick="presetDays(6)">Last 7 days</button>
                    <button class="btn btn-outline-secondary" onclick="presetMonth()">This Month</button>
                </div>
            </form>
        </div>
    </div>

    <div class="row g-3">
        <div class="col-lg-6">
            <div class="card h-100 shadow-sm">
                <div class="card-body">
                    <div class="d-flex justify-content-between align-items-center mb-2">
                        <h5 class="mb-0">Sales Summary</h5>
                        <a class="btn btn-primary btn-sm" id="btn-summary" href="#">Export CSV</a>
                    </div>
                    <div class="text-muted small">Totals for orders, units, revenue, and average order value.</div>
                </div>
            </div>
        </div>
        <div class="col-lg-6">
            <div class="card h-100 shadow-sm">
                <div class="card-body">
                    <div class="d-flex justify-content-between align-items-center mb-2">
                        <h5 class="mb-0">Sales by Item</h5>
                        <a class="btn btn-primary btn-sm" id="btn-item" href="#">Export CSV</a>
                    </div>
                    <div class="text-muted small">Book performance: quantity, revenue, average price.</div>
                </div>
            </div>
        </div>
        <div class="col-lg-6">
            <div class="card h-100 shadow-sm">
                <div class="card-body">
                    <div class="d-flex justify-content-between align-items-center mb-2">
                        <h5 class="mb-0">Sales by Customer</h5>
                        <a class="btn btn-primary btn-sm" id="btn-customer" href="#">Export CSV</a>
                    </div>
                    <div class="text-muted small">Orders, units, and spend per customer.</div>
                </div>
            </div>
        </div>
        <div class="col-lg-6">
            <div class="card h-100 shadow-sm">
                <div class="card-body">
                    <div class="d-flex justify-content-between align-items-center mb-2">
                        <h5 class="mb-0">Profitability by Item</h5>
                        <a class="btn btn-primary btn-sm" id="btn-profit" href="#">Export CSV</a>
                    </div>
                    <div class="text-muted small">Revenue, cost, profit, and margin per book.</div>
                </div>
            </div>
        </div>
    </div>
</div>
<script>
    function qs(id){return document.getElementById(id);}    
    function buildUrl(type){
        const f = qs('from').value; const t = qs('to').value;
        return 'ReportsExport?type='+encodeURIComponent(type)+'&from='+encodeURIComponent(f)+'&to='+encodeURIComponent(t);
    }
    function wire(){
        qs('btn-summary').href = buildUrl('summary');
        qs('btn-item').href = buildUrl('item');
        qs('btn-customer').href = buildUrl('customer');
        qs('btn-profit').href = buildUrl('profit');
    }
    function presetDays(days){
        const now = new Date();
        const to = now.toISOString().slice(0,10);
        const fromDate = new Date(now.getTime() - days*24*60*60*1000);
        const from = fromDate.toISOString().slice(0,10);
        qs('from').value = from; qs('to').value = to; wire(); return false;
    }
    function presetMonth(){
        const now = new Date();
        const y = now.getFullYear();
        const m = now.getMonth();
        const first = new Date(y, m, 1).toISOString().slice(0,10);
        const last = new Date(y, m+1, 0).toISOString().slice(0,10);
        qs('from').value = first; qs('to').value = last; wire(); return false;
    }
    document.addEventListener('DOMContentLoaded', wire);
    ['from','to'].forEach(id=>{document.getElementById(id).addEventListener('change', wire)});
</script>
</body>
</html>
