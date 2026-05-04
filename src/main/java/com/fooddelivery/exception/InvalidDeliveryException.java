package com.fooddelivery.exception;

/**
 * Exception thrown for invalid delivery operations
 */
public class InvalidDeliveryException extends DeliverySystemException {
    public InvalidDeliveryException(String message) {
        super(message);
    }
}
