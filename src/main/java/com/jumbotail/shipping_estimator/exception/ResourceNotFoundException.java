package com.jumbotail.shipping_estimator.exception;


/**
 * Thrown when a requested resource is not found in the database
 * Example: Customer ID 999 doesn't exist
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}