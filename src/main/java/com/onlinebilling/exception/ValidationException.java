package com.onlinebilling.exception;

import java.util.ArrayList;
import java.util.List;

/**
 * Exception thrown when input validation fails.
 */
public class ValidationException extends ApplicationException {
    private final List<String> validationErrors;

    public ValidationException(String message, String userMessage, List<String> validationErrors) {
        super("VALIDATION_ERROR", message, userMessage);
        this.validationErrors = validationErrors != null ? new ArrayList<>(validationErrors) : new ArrayList<>();
    }

    public ValidationException(String message, String userMessage) {
        this(message, userMessage, null);
    }

    public List<String> getValidationErrors() {
        return new ArrayList<>(validationErrors);
    }
}
