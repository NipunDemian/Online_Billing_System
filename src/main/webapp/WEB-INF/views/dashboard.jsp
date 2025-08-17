<%--
  Created by IntelliJ IDEA.
  User: nipun
  Date: 8/3/2025
  Time: 9:12 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="com.onlinebilling.business.User.model.User" %>
<%@ page session="true" %>
<%
    User loggedInUser = (User) session.getAttribute("user");
    if (loggedInUser == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Font Awesome for icons -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css" integrity="sha512-DTOQO9RWCH3ppGqcWaEA1BIZOC6xxalwEsw9c2QQeAIftl+Vegovlnee1c9QX4TctnWMn13TZye+giMm8e2LwA==" crossorigin="anonymous" referrerpolicy="no-referrer" />
    <style>
        body {
            display: flex;
            min-height: 100vh;
            flex-direction: column;
        }
        .main-content {
            margin-left: 250px;
            padding: 20px;
            flex: 1;
        }
        .card-title-small { font-size: .9rem; color: #6c757d; }
        .table-sm td, .table-sm th { padding: .4rem .5rem; }
    </style>
</head>
<body>
<%@ include file="includes/sidebar.jspf" %>

<div class="main-content">
    <%@ include file="includes/navbar.jspf" %>

    <div class="content mt-4">
        <%@ include file="includes/toast.jspf" %>

        <c:if test="${not empty dashboardError}">
            <div class="alert alert-danger">${dashboardError}</div>
        </c:if>

        <div class="row g-3 mb-3">
            <div class="col-md-3">
                <div class="card h-100 bg-primary text-white shadow-sm">
                    <div class="card-body">
                        <div class="d-flex justify-content-between align-items-center">
                            <div>
                                <div class="card-title-small text-white-50">Inventory: Total Books</div>
                                <div class="fs-3 fw-bold">${inv_total_books}</div>
                            </div>
                            <div class="display-6"><i class="fa-solid fa-book-open"></i></div>
                        </div>
                    </div>
                </div>
            </div>
            <div class="col-md-3">
                <div class="card h-100 bg-info text-white shadow-sm">
                    <div class="card-body">
                        <div class="d-flex justify-content-between align-items-center">
                            <div>
                                <div class="card-title-small text-white-50">Inventory: Total Units</div>
                                <div class="fs-3 fw-bold">${inv_total_units}</div>
                            </div>
                            <div class="display-6"><i class="fa-solid fa-boxes-stacked"></i></div>
                        </div>
                    </div>
                </div>
            </div>
            <div class="col-md-3">
                <div class="card h-100 bg-success text-white shadow-sm">
                    <div class="card-body">
                        <div class="d-flex justify-content-between align-items-center">
                            <div>
                                <div class="card-title-small text-white-50">Customers</div>
                                <div class="fs-3 fw-bold">${total_customers}</div>
                            </div>
                            <div class="display-6"><i class="fa-solid fa-users"></i></div>
                        </div>
                    </div>
                </div>
            </div>
            <div class="col-md-3">
                <div class="card h-100 bg-warning text-dark shadow-sm">
                    <div class="card-body">
                        <div class="d-flex justify-content-between align-items-center">
                            <div>
                                <div class="card-title-small text-dark-50">Week Range</div>
                                <div class="fw-semibold">${week_from} to ${week_to}</div>
                            </div>
                            <div class="display-6"><i class="fa-solid fa-calendar-days"></i></div>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <div class="row g-3">
            <div class="col-lg-6">
                <div class="card h-100 shadow-sm">
                    <div class="card-header bg-primary text-white">
                        Top 5 Sold Products (Last 7 Days)
                    </div>
                    <div class="card-body">
                        <div class="table-responsive">
                            <table class="table table-sm table-striped table-hover align-middle">
                                <thead class="table-primary">
                                <tr>
                                    <th>Book ID</th>
                                    <th>Title</th>
                                    <th class="text-end">Qty</th>
                                </tr>
                                </thead>
                                <tbody>
                                <c:forEach items="${top_sold}" var="row">
                                    <tr>
                                        <td>${row.book_id}</td>
                                        <td>${row.title}</td>
                                        <td class="text-end">${row.qty}</td>
                                    </tr>
                                </c:forEach>
                                <c:if test="${empty top_sold}">
                                    <tr><td colspan="3" class="text-center text-muted">No data</td></tr>
                                </c:if>
                                </tbody>
                            </table>
                        </div>
                    </div>
                </div>
            </div>
            <div class="col-lg-6">
                <div class="card h-100 shadow-sm">
                    <div class="card-header bg-success text-white">
                        Top 5 Sales Amounts (Last 7 Days)
                    </div>
                    <div class="card-body">
                        <div class="table-responsive">
                            <table class="table table-sm table-striped table-hover align-middle">
                                <thead class="table-success">
                                <tr>
                                    <th>Order #</th>
                                    <th>Account #</th>
                                    <th class="text-end">Amount</th>
                                </tr>
                                </thead>
                                <tbody>
                                <c:forEach items="${top_amounts}" var="row">
                                    <tr>
                                        <td>${row.order_id}</td>
                                        <td>${row.account_number}</td>
                                        <td class="text-end">${row.amount}</td>
                                    </tr>
                                </c:forEach>
                                <c:if test="${empty top_amounts}">
                                    <tr><td colspan="3" class="text-center text-muted">No data</td></tr>
                                </c:if>
                                </tbody>
                            </table>
                        </div>
                    </div>
                </div>
            </div>
            <div class="col-lg-6">
                <div class="card h-100 shadow-sm">
                    <div class="card-header bg-warning">
                        Frequently Visited Customers (Last 30 Days)
                    </div>
                    <div class="card-body">
                        <div class="table-responsive">
                            <table class="table table-sm table-striped table-hover align-middle">
                                <thead class="table-warning">
                                <tr>
                                    <th>Account #</th>
                                    <th>Name</th>
                                    <th class="text-end">Visits</th>
                                </tr>
                                </thead>
                                <tbody>
                                <c:forEach items="${top_visits}" var="row">
                                    <tr>
                                        <td>${row.account_number}</td>
                                        <td>${row.name}</td>
                                        <td class="text-end">${row.visits}</td>
                                    </tr>
                                </c:forEach>
                                <c:if test="${empty top_visits}">
                                    <tr><td colspan="3" class="text-center text-muted">No data</td></tr>
                                </c:if>
                                </tbody>
                            </table>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <%@ include file="includes/footer.jspf" %>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

