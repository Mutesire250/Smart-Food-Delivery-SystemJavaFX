package com.fooddelivery.model;

import com.fooddelivery.exception.InvalidDeliveryException;

/**
 * Delivery class - manages delivery information
 */
public class Delivery {
    private String location;
    private String status;
    private Order order;

    public Delivery(String location, Order order) {
        if (location == null || location.trim().isEmpty()) {
            throw new InvalidDeliveryException("Delivery location cannot be empty.");
        }
        if (order == null) {
            throw new InvalidDeliveryException("Order cannot be null for delivery.");
        }
        this.location = location;
        this.order = order;
        this.status = "Pending";
    }

    public void trackDelivery() {
        System.out.println("Tracking Order #" + order.getOrderId() + ": Status = " + status);
    }

    public void deliver() {
        if ("Delivered".equals(this.status)) {
            throw new InvalidDeliveryException("Order #" + order.getOrderId() + " has already been delivered.");
        }
        this.status = "Out for Delivery";
        System.out.println("Delivery in progress to: " + location);
        this.status = "Delivered";
        System.out.println("Order #" + order.getOrderId() + " delivered to " + location);
    }

    public String getStatus() {
        return status;
    }

    public String getLocation() {
        return location;
    }

    public Order getOrder() {
        return order;
    }

    @Override
    public String toString() {
        return "Delivery{" +
                "location='" + location + '\'' +
                ", status='" + status + '\'' +
                ", orderId=" + order.getOrderId() +
                '}';
    }
}
