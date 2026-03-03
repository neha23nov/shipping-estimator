package com.jumbotail.shipping_estimator.exception;

/**
 * Thrown when request has invalid or missing parameters
 * Example: deliverySpeed is "superfast" which doesn't exist
 */
public class InvalidRequestException extends RuntimeException {

    public InvalidRequestException(String message) {
        super(message);
    }
}