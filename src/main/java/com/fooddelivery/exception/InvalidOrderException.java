package com.fooddelivery.exception;

/**
 * Exception thrown for invalid order operations
 */
public class InvalidOrderException extends DeliverySystemException {
    public InvalidOrderException(String message) {
        super(message);
    }
}
