package com.onlinebilling.exception;

/**
 * Base exception class for all application-specific exceptions.
 */
public class ApplicationException extends RuntimeException {
    private final String errorCode;
    private final String userMessage;

    public ApplicationException(String errorCode, String message, String userMessage) {
        super(message);
        this.errorCode = errorCode;
        this.userMessage = userMessage != null ? userMessage : message;
    }

    public ApplicationException(String errorCode, String message, String userMessage, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
        this.userMessage = userMessage != null ? userMessage : message;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public String getUserMessage() {
        return userMessage;
    }
}
