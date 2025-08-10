package com.onlinebilling.exception;

/**
 * Exception thrown when there is an error accessing the data layer.
 */
public class DataAccessException extends ApplicationException {
    public DataAccessException(String message, Throwable cause) {
        super("DATA_ACCESS_ERROR", 
              "Error accessing data: " + message, 
              "An error occurred while accessing data. Please try again later.", 
              cause);
    }

    public DataAccessException(String message) {
        this(message, null);
    }
}
