package com.fooddelivery.exception;

/**
 * Base exception for Delivery System
 */
public class DeliverySystemException extends Exception {
    public DeliverySystemException(String message) {
        super(message);
    }

    public DeliverySystemException(String message, Throwable cause) {
        super(message, cause);
    }
}
