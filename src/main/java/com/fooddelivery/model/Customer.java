package com.fooddelivery.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Customer class - extends User
 */
public class Customer extends User {
    private List<Order> orderHistory;

    public Customer(String name, String email) {
        super(name, email);
        this.orderHistory = new ArrayList<>();
    }

    @Override
    public void displayInfo() {
        System.out.println("=== Customer Profile ===");
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Total Orders: " + orderHistory.size());
    }

    public Order placeOrder(int orderId, String itemName, double price) {
        Order newOrder = new Order(orderId, itemName, price);
        orderHistory.add(newOrder);
        return newOrder;
    }

    public List<Order> getOrderHistory() {
        return new ArrayList<>(orderHistory);
    }

    public void cancelOrder(Order order) {
        if (orderHistory.remove(order)) {
            System.out.println("Order #" + order.getOrderId() + " has been removed from history.");
        }
    }

    public double getTotalSpent() {
        return orderHistory.stream()
                .mapToDouble(Order::getPrice)
                .sum();
    }

    @Override
    public String toString() {
        return "Customer{" +
                "name='" + getName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", orderCount=" + orderHistory.size() +
                ", totalSpent=$" + String.format("%.2f", getTotalSpent()) +
                '}';
    }
}
