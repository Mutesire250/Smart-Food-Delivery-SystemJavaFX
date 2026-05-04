package com.fooddelivery.model;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Restaurant class - manages menu and customer relationships
 */
public class Restaurant {
    private String restaurantName;
    private Map<String, Double> menu;
    private Set<String> servedCustomerEmails;

    public Restaurant(String restaurantName) {
        this.restaurantName = restaurantName;
        this.menu = new HashMap<>();
        this.servedCustomerEmails = new HashSet<>();
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void addMenuItem(String item, double price) {
        menu.put(item, price);
    }

    public Double getPrice(String item) {
        return menu.get(item);
    }

    public void removeMenuItem(String item) {
        menu.remove(item);
    }

    public void prepareOrder(Order order, Customer customer) {
        if (order == null || customer == null) {
            throw new IllegalArgumentException("Order and Customer cannot be null.");
        }
        servedCustomerEmails.add(customer.getEmail());
    }

    public int getUniqueCustomerCount() {
        return servedCustomerEmails.size();
    }

    public Map<String, Double> getMenu() {
        return new HashMap<>(menu);
    }

    public Set<String> getServedCustomers() {
        return new HashSet<>(servedCustomerEmails);
    }

    @Override
    public String toString() {
        return "Restaurant{" +
                "name='" + restaurantName + '\'' +
                ", menuItems=" + menu.size() +
                ", uniqueCustomers=" + servedCustomerEmails.size() +
                '}';
    }
}
