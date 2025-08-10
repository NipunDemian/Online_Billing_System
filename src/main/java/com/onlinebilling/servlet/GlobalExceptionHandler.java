package com.onlinebilling.servlet;

import com.onlinebilling.exception.ApplicationException;
import com.onlinebilling.exception.DataAccessException;
import com.onlinebilling.exception.ValidationException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;

/**
 * Global exception handler for the application.
 * This servlet is mapped to handle all errors in web.xml.
 */
public class GlobalExceptionHandler extends HttpServlet {
    
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Get the exception details
        Throwable throwable = (Throwable) request.getAttribute(RequestDispatcher.ERROR_EXCEPTION);
        Integer statusCode = (Integer) request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        String servletName = (String) request.getAttribute(RequestDispatcher.ERROR_SERVLET_NAME);
        String requestUri = (String) request.getAttribute(RequestDispatcher.ERROR_REQUEST_URI);
        
        // Set default error attributes
        String errorCode = "GENERAL_ERROR";
        String errorMessage = "An unexpected error occurred";
        String userMessage = "We're sorry, but something went wrong. Please try again later.";
        
        // Handle specific exception types
        if (throwable != null) {
            if (throwable instanceof ApplicationException) {
                ApplicationException appEx = (ApplicationException) throwable;
                errorCode = appEx.getErrorCode();
                errorMessage = appEx.getMessage();
                userMessage = appEx.getUserMessage();
                
                // Set appropriate status code based on exception type
                if (appEx instanceof ValidationException) {
                    statusCode = HttpServletResponse.SC_BAD_REQUEST;
                    request.setAttribute("validationErrors", ((ValidationException) appEx).getValidationErrors());
                } else if (appEx instanceof DataAccessException) {
                    statusCode = HttpServletResponse.SC_INTERNAL_SERVER_ERROR;
                }
            } else if (throwable instanceof ServletException) {
                errorMessage = "Servlet error: " + throwable.getMessage();
                statusCode = HttpServletResponse.SC_INTERNAL_SERVER_ERROR;
            } else if (throwable instanceof IOException) {
                errorMessage = "I/O error: " + throwable.getMessage();
                statusCode = HttpServletResponse.SC_INTERNAL_SERVER_ERROR;
            }
            
            // Log the full stack trace
            StringWriter sw = new StringWriter();
            throwable.printStackTrace(new PrintWriter(sw));
            String stackTrace = sw.toString();
            
            // Log the error (in a real app, use a proper logging framework)
            System.err.println("ERROR: " + errorMessage);
            System.err.println("Stack Trace: " + stackTrace);
            
            // Store error details in request for the error page
            request.setAttribute("errorCode", errorCode);
            request.setAttribute("errorMessage", errorMessage);
            request.setAttribute("userMessage", userMessage);
            request.setAttribute("stackTrace", stackTrace);
        } else if (statusCode != null) {
            errorMessage = "HTTP " + statusCode + " - " + getStatusMessage(statusCode);
            userMessage = getFriendlyStatusMessage(statusCode);
            
            request.setAttribute("errorCode", "HTTP_" + statusCode);
            request.setAttribute("errorMessage", errorMessage);
            request.setAttribute("userMessage", userMessage);
        }
        
        // Set the status code
        if (statusCode != null) {
            response.setStatus(statusCode);
        } else {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
        
        // Forward to the appropriate error page
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/error.jsp");
        dispatcher.forward(request, response);
    }
    
    private String getStatusMessage(int statusCode) {
        switch (statusCode) {
            case 400: return "Bad Request";
            case 401: return "Unauthorized";
            case 403: return "Forbidden";
            case 404: return "Not Found";
            case 405: return "Method Not Allowed";
            case 500: return "Internal Server Error";
            case 503: return "Service Unavailable";
            default: return "Error";
        }
    }
    
    private String getFriendlyStatusMessage(int statusCode) {
        switch (statusCode) {
            case 400: return "The request was invalid or cannot be served.";
            case 401: return "You need to be logged in to access this page.";
            case 403: return "You don't have permission to access this resource.";
            case 404: return "The page you're looking for doesn't exist.";
            case 405: return "The requested method is not allowed.";
            case 500: return "We're sorry, but something went wrong on our end. Please try again later.";
            case 503: return "The service is currently unavailable. Please try again later.";
            default: return "An unexpected error occurred.";
        }
    }
}
