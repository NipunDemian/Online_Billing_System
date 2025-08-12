<%--<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>--%>
<%--&lt;%&ndash;<%@ taglib prefix="c" uri="jakarta.tags.core" %>&ndash;%&gt;--%>
<%--<!DOCTYPE html>--%>
<%--<html lang="en">--%>
<%--<head>--%>
<%--    <meta charset="UTF-8">--%>
<%--    <meta name="viewport" content="width=device-width, initial-scale=1.0">--%>
<%--    <title>Error - Online Billing System</title>--%>
<%--    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">--%>
<%--    <style>--%>
<%--        .error-container {--%>
<%--            max-width: 800px;--%>
<%--            margin: 50px auto;--%>
<%--            padding: 20px;--%>
<%--            border-radius: 8px;--%>
<%--            box-shadow: 0 0 15px rgba(0, 0, 0, 0.1);--%>
<%--        }--%>
<%--        .error-header {--%>
<%--            border-bottom: 1px solid #eee;--%>
<%--            padding-bottom: 15px;--%>
<%--            margin-bottom: 20px;--%>
<%--        }--%>
<%--        .error-details {--%>
<%--            background-color: #f8f9fa;--%>
<%--            border-radius: 5px;--%>
<%--            padding: 15px;--%>
<%--            margin-top: 20px;--%>
<%--            display: none;--%>
<%--        }--%>
<%--        .error-code {--%>
<%--            font-size: 0.9em;--%>
<%--            color: #6c757d;--%>
<%--        }--%>
<%--    </style>--%>
<%--</head>--%>
<%--<body>--%>
<%--    <div class="container error-container">--%>
<%--        <div class="error-header text-center">--%>
<%--            <h1 class="text-danger">--%>
<%--                <i class="bi bi-exclamation-triangle-fill"></i> Oops! Something went wrong--%>
<%--            </h1>--%>
<%--            <p class="lead">${requestScope.userMessage}</p>--%>
<%--            <c:if test="${not empty requestScope.errorCode}">--%>
<%--                <span class="badge bg-secondary error-code">Error Code: ${requestScope.errorCode}</span>--%>
<%--            </c:if>--%>
<%--        </div>--%>
<%--        --%>
<%--        <div class="text-center mb-4">--%>
<%--            <p>We're sorry for the inconvenience. The error has been logged and our team has been notified.</p>--%>
<%--            <a href="${pageContext.request.contextPath}/" class="btn btn-primary">--%>
<%--                <i class="bi bi-house-door"></i> Return to Home--%>
<%--            </a>--%>
<%--            <button id="showDetailsBtn" class="btn btn-outline-secondary ms-2">--%>
<%--                <i class="bi bi-info-circle"></i> Show Details--%>
<%--            </button>--%>
<%--        </div>--%>
<%--        --%>
<%--        <div id="errorDetails" class="error-details">--%>
<%--            <h5>Error Details:</h5>--%>
<%--            <c:if test="${not empty requestScope.errorMessage}">--%>
<%--                <p><strong>Message:</strong> ${requestScope.errorMessage}</p>--%>
<%--            </c:if>--%>
<%--            --%>
<%--            <c:if test="${not empty requestScope.validationErrors}">--%>
<%--                <div class="mt-3">--%>
<%--                    <h6>Validation Errors:</h6>--%>
<%--                    <ul class="list-group">--%>
<%--                        <c:forEach items="${requestScope.validationErrors}" var="error">--%>
<%--                            <li class="list-group-item list-group-item-danger">${error}</li>--%>
<%--                        </c:forEach>--%>
<%--                    </ul>--%>
<%--                </div>--%>
<%--            </c:if>--%>
<%--            --%>
<%--            <c:if test="${not empty requestScope.stackTrace and pageContext.request.isUserInRole('ADMIN')}">--%>
<%--                <div class="mt-3">--%>
<%--                    <h6>Stack Trace (Admin Only):</h6>--%>
<%--                    <pre class="bg-dark text-white p-3 rounded">${requestScope.stackTrace}</pre>--%>
<%--                </div>--%>
<%--            </c:if>--%>
<%--        </div>--%>
<%--    </div>--%>

<%--    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>--%>
<%--    <script>--%>
<%--        document.getElementById('showDetailsBtn').addEventListener('click', function() {--%>
<%--            const detailsDiv = document.getElementById('errorDetails');--%>
<%--            const btn = this;--%>
<%--            --%>
<%--            if (detailsDiv.style.display === 'none' || !detailsDiv.style.display) {--%>
<%--                detailsDiv.style.display = 'block';--%>
<%--                btn.innerHTML = '<i class="bi bi-eye-slash"></i> Hide Details';--%>
<%--            } else {--%>
<%--                detailsDiv.style.display = 'none';--%>
<%--                btn.innerHTML = '<i class="bi bi-info-circle"></i> Show Details';--%>
<%--            }--%>
<%--        });--%>
<%--    </script>--%>
<%--</body>--%>
<%--</html>--%>
