package com.fooddelivery.exception;

/**
 * Exception thrown for invalid user operations
 */
public class InvalidUserException extends DeliverySystemException {
    public InvalidUserException(String message) {
        super(message);
    }
}
