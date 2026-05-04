package com.fooddelivery.model;

import com.fooddelivery.logger.AppLogger;
import java.io.*;
import java.util.*;

/**
 * DataPersistence class - handles file I/O operations for data persistence
 */
public class DataPersistence {
    private static final String DATA_DIR = "data";
    private static final String CUSTOMERS_FILE = "customers.csv";
    private static final String ORDERS_FILE = "orders.csv";
    private static final String MENU_FILE = "menu.csv";

    /**
     * Initialize data directory
     */
    public static void initializeDataDirectory() {
        File directory = new File(DATA_DIR);
        if (!directory.exists()) {
            directory.mkdir();
            AppLogger.info("Data directory created: " + DATA_DIR);
        }
    }

    /**
     * Save customer to file
     */
    public static void saveCustomer(Customer customer) {
        initializeDataDirectory();
        try (FileWriter writer = new FileWriter(getFilePath(CUSTOMERS_FILE), true);
             BufferedWriter bufferedWriter = new BufferedWriter(writer)) {
            
            File file = new File(getFilePath(CUSTOMERS_FILE));
            if (file.length() == 0) {
                bufferedWriter.write("Name,Email,OrderCount,TotalSpent\n");
            }
            
            String line = customer.getName() + "," + customer.getEmail() + "," + 
                         customer.getOrderHistory().size() + "," + 
                         String.format("%.2f", customer.getTotalSpent());
            bufferedWriter.write(line + "\n");
            bufferedWriter.flush();
            
            AppLogger.info("Customer saved: " + customer.getName());
        } catch (IOException e) {
            AppLogger.error("Error saving customer: " + e.getMessage());
        }
    }

    /**
     * Load all customers from file
     */
    public static List<Customer> loadCustomers() {
        List<Customer> customers = new ArrayList<>();
        File file = new File(getFilePath(CUSTOMERS_FILE));
        
        if (!file.exists()) {
            AppLogger.debug("No customer file found.");
            return customers;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isHeader = true;
            
            while ((line = reader.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                
                String[] data = line.split(",");
                if (data.length >= 2) {
                    try {
                        Customer customer = new Customer(data[0], data[1]);
                        customers.add(customer);
                    } catch (Exception e) {
                        AppLogger.error("Error loading customer: " + e.getMessage());
                    }
                }
            }
            
            AppLogger.info("Loaded " + customers.size() + " customers");
        } catch (IOException e) {
            AppLogger.error("Error loading customers: " + e.getMessage());
        }
        
        return customers;
    }

    /**
     * Save order to file
     */
    public static void saveOrder(Order order, String customerName) {
        initializeDataDirectory();
        try (FileWriter writer = new FileWriter(getFilePath(ORDERS_FILE), true);
             BufferedWriter bufferedWriter = new BufferedWriter(writer)) {
            
            File file = new File(getFilePath(ORDERS_FILE));
            if (file.length() == 0) {
                bufferedWriter.write("OrderID,ItemName,Price,CustomerName,Timestamp\n");
            }
            
            String line = order.getOrderId() + "," + order.getItemName() + "," + 
                         String.format("%.2f", order.getPrice()) + "," + customerName + "," + 
                         System.currentTimeMillis();
            bufferedWriter.write(line + "\n");
            bufferedWriter.flush();
            
            AppLogger.logAction(customerName, "PLACE_ORDER", order.toString());
        } catch (IOException e) {
            AppLogger.error("Error saving order: " + e.getMessage());
        }
    }

    /**
     * Load all orders from file
     */
    public static List<Order> loadOrders() {
        List<Order> orders = new ArrayList<>();
        File file = new File(getFilePath(ORDERS_FILE));
        
        if (!file.exists()) {
            AppLogger.debug("No orders file found.");
            return orders;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isHeader = true;
            
            while ((line = reader.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                
                String[] data = line.split(",");
                if (data.length >= 3) {
                    try {
                        Order order = new Order(Integer.parseInt(data[0]), data[1], 
                                              Double.parseDouble(data[2]));
                        orders.add(order);
                    } catch (Exception e) {
                        AppLogger.error("Error loading order: " + e.getMessage());
                    }
                }
            }
            
            AppLogger.info("Loaded " + orders.size() + " orders");
        } catch (IOException e) {
            AppLogger.error("Error loading orders: " + e.getMessage());
        }
        
        return orders;
    }

    /**
     * Clear all data files
     */
    public static void clearAllData() {
        clearFile(CUSTOMERS_FILE);
        clearFile(ORDERS_FILE);
        clearFile(MENU_FILE);
    }

    /**
     * Clear a specific data file
     */
    private static void clearFile(String filename) {
        File file = new File(getFilePath(filename));
        if (file.exists() && file.delete()) {
            AppLogger.info("Cleared: " + filename);
        }
    }

    /**
     * Get the full file path for a given filename
     */
    private static String getFilePath(String filename) {
        return DATA_DIR + File.separator + filename;
    }
}
