package com.fooddelivery.controller;

import com.fooddelivery.model.*;
import com.fooddelivery.logger.AppLogger;
import java.util.*;

/**
 * FoodDeliveryController - Main controller for business logic
 */
public class FoodDeliveryController {
    private Restaurant restaurant;
    private Inventory inventory;
    private List<Customer> customers;
    private List<Order> allOrders;
    private Customer currentCustomer;

    public FoodDeliveryController() {
        this.restaurant = new Restaurant("Miribe Kitchen");
        this.inventory = new Inventory();
        this.customers = DataPersistence.loadCustomers();
        this.allOrders = DataPersistence.loadOrders();
        this.currentCustomer = null;
        
        // Load inventory items into restaurant menu
        for (Map.Entry<String, Double> item : inventory.getAllItems().entrySet()) {
            restaurant.addMenuItem(item.getKey(), item.getValue());
        }
        
        AppLogger.info("FoodDeliveryController initialized");
    }

    // ============ CUSTOMER MANAGEMENT ============

    public boolean registerCustomer(String name, String email) {
        try {
            Customer customer = new Customer(name, email);
            customers.add(customer);
            DataPersistence.saveCustomer(customer);
            AppLogger.logAction(name, "REGISTER", "Email: " + email);
            return true;
        } catch (Exception e) {
            AppLogger.error("Registration failed: " + e.getMessage());
            return false;
        }
    }

    public boolean loginCustomer(String email) {
        for (Customer customer : customers) {
            if (customer.getEmail().equalsIgnoreCase(email)) {
                currentCustomer = customer;
                AppLogger.logAction(customer.getName(), "LOGIN", "Email: " + email);
                return true;
            }
        }
        AppLogger.warning("Login failed: Customer not found - " + email);
        return false;
    }

    public Customer getCurrentCustomer() {
        return currentCustomer;
    }

    public void logoutCustomer() {
        if (currentCustomer != null) {
            AppLogger.logAction(currentCustomer.getName(), "LOGOUT", "");
            currentCustomer = null;
        }
    }

    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers);
    }

    // ============ ORDER MANAGEMENT ============

    public Order placeOrder(String itemName, int quantity) {
        if (currentCustomer == null) {
            AppLogger.error("Cannot place order: No customer logged in");
            return null;
        }

        Double price = restaurant.getPrice(itemName);
        if (price == null) {
            AppLogger.error("Item not found in menu: " + itemName);
            return null;
        }

        try {
            int orderId = 200 + allOrders.size();
            Order order = currentCustomer.placeOrder(orderId, itemName, price * quantity);
            restaurant.prepareOrder(order, currentCustomer);
            allOrders.add(order);
            
            DataPersistence.saveOrder(order, currentCustomer.getName());
            AppLogger.logAction(currentCustomer.getName(), "PLACE_ORDER", 
                    quantity + "x " + itemName + " @ $" + String.format("%.2f", price * quantity));
            return order;
        } catch (Exception e) {
            AppLogger.error("Error placing order: " + e.getMessage());
            return null;
        }
    }

    public List<Order> getCurrentCustomerOrders() {
        if (currentCustomer == null) {
            return new ArrayList<>();
        }
        return currentCustomer.getOrderHistory();
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(allOrders);
    }

    public double getCurrentCustomerTotal() {
        if (currentCustomer == null) {
            return 0.0;
        }
        return currentCustomer.getTotalSpent();
    }

    // ============ MENU MANAGEMENT ============

    public Map<String, Double> getMenuItems() {
        return restaurant.getMenu();
    }

    public void addMenuItemFromInventory(String itemName, double price) {
        restaurant.addMenuItem(itemName, price);
        inventory.addItem(itemName, price);
        inventory.saveToFile();
        AppLogger.logAction("SYSTEM", "ADD_MENU_ITEM", itemName + " @ $" + price);
    }

    public void removeMenuItem(String itemName) {
        restaurant.removeMenuItem(itemName);
        inventory.removeItem(itemName);
        inventory.saveToFile();
        AppLogger.logAction("SYSTEM", "REMOVE_MENU_ITEM", itemName);
    }

    public Inventory getInventory() {
        return inventory;
    }

    // ============ DELIVERY MANAGEMENT ============

    public Delivery createDelivery(Order order, String location) {
        try {
            Delivery delivery = new Delivery(location, order);
            delivery.trackDelivery();
            delivery.deliver();
            
            AppLogger.logAction(currentCustomer != null ? currentCustomer.getName() : "SYSTEM", 
                    "CREATE_DELIVERY", "Order #" + order.getOrderId() + " to " + location);
            return delivery;
        } catch (Exception e) {
            AppLogger.error("Error creating delivery: " + e.getMessage());
            return null;
        }
    }

    // ============ STATISTICS ============

    public int getTotalCustomers() {
        return customers.size();
    }

    public int getTotalOrders() {
        return allOrders.size();
    }

    public double getTotalRevenue() {
        return allOrders.stream()
                .mapToDouble(Order::getPrice)
                .sum();
    }

    public String getSystemStats() {
        return String.format(
                "System Statistics:\n" +
                "- Total Customers: %d\n" +
                "- Total Orders: %d\n" +
                "- Total Revenue: $%.2f\n" +
                "- Menu Items: %d\n" +
                "- Unique Customers Served: %d",
                getTotalCustomers(),
                getTotalOrders(),
                getTotalRevenue(),
                restaurant.getMenu().size(),
                restaurant.getUniqueCustomerCount()
        );
    }
}
