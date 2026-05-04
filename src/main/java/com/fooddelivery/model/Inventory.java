package com.fooddelivery.model;

import com.fooddelivery.logger.AppLogger;
import java.io.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Inventory class - manages menu items from inventory.txt
 */
public class Inventory {
    private static final String INVENTORY_FILE = "inventory.txt";
    private Map<String, Double> items;

    public Inventory() {
        this.items = new HashMap<>();
        loadFromFile();
    }

    /**
     * Load inventory from inventory.txt file
     */
    public void loadFromFile() {
        File file = new File(INVENTORY_FILE);
        
        if (!file.exists()) {
            AppLogger.warning("Inventory file not found. Creating default inventory.");
            createDefaultInventory();
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int count = 0;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty() && !line.startsWith("#")) {
                    String[] parts = line.split(",");
                    if (parts.length == 2) {
                        try {
                            String itemName = parts[0].trim();
                            double price = Double.parseDouble(parts[1].trim());
                            items.put(itemName, price);
                            count++;
                        } catch (NumberFormatException e) {
                            AppLogger.warning("Invalid price format in inventory: " + line);
                        }
                    }
                }
            }
            AppLogger.info("Loaded " + count + " items from inventory.txt");
        } catch (IOException e) {
            AppLogger.error("Error loading inventory: " + e.getMessage());
        }
    }

    /**
     * Save inventory to inventory.txt file
     */
    public void saveToFile() {
        try (FileWriter writer = new FileWriter(INVENTORY_FILE, false);
             BufferedWriter bufferedWriter = new BufferedWriter(writer)) {
            bufferedWriter.write("# Food Delivery System Inventory\n");
            bufferedWriter.write("# Format: ItemName,Price\n\n");
            
            for (Map.Entry<String, Double> entry : items.entrySet()) {
                bufferedWriter.write(entry.getKey() + "," + String.format("%.2f", entry.getValue()) + "\n");
            }
            bufferedWriter.flush();
            AppLogger.info("Inventory saved to " + INVENTORY_FILE);
        } catch (IOException e) {
            AppLogger.error("Error saving inventory: " + e.getMessage());
        }
    }

    /**
     * Add item to inventory
     */
    public void addItem(String itemName, double price) {
        if (itemName == null || itemName.trim().isEmpty()) {
            throw new IllegalArgumentException("Item name cannot be empty");
        }
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be greater than 0");
        }
        items.put(itemName, price);
        AppLogger.logAction("SYSTEM", "ADD_ITEM", "Item: " + itemName + ", Price: $" + price);
    }

    /**
     * Remove item from inventory
     */
    public void removeItem(String itemName) {
        if (items.remove(itemName) != null) {
            AppLogger.logAction("SYSTEM", "REMOVE_ITEM", "Item: " + itemName);
        }
    }

    /**
     * Get item price
     */
    public Double getPrice(String itemName) {
        return items.get(itemName);
    }

    /**
     * Get all items
     */
    public Map<String, Double> getAllItems() {
        return new HashMap<>(items);
    }

    /**
     * Check if item exists
     */
    public boolean hasItem(String itemName) {
        return items.containsKey(itemName);
    }

    /**
     * Get inventory size
     */
    public int getItemCount() {
        return items.size();
    }

    /**
     * Create default inventory
     */
    private void createDefaultInventory() {
        addItem("Pizza", 12.99);
        addItem("Burger", 8.50);
        addItem("Pasta", 10.00);
        addItem("Salad", 7.25);
        addItem("Chicken Wings", 9.99);
        addItem("Biryani", 11.50);
        saveToFile();
    }

    @Override
    public String toString() {
        return "Inventory{" +
                "itemCount=" + items.size() +
                ", items=" + items.keySet() +
                '}';
    }
}
