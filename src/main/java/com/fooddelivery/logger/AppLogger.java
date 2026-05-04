package com.fooddelivery.logger;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * Logger utility for writing logs to logs.txt file
 */
public class AppLogger {
    private static final String LOGS_FILE = "logs.txt";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Write log message to file
     */
    public static void log(String level, String message) {
        String timestamp = LocalDateTime.now().format(DATE_FORMATTER);
        String logEntry = String.format("[%s] %s - %s", timestamp, level, message);
        
        try (FileWriter writer = new FileWriter(LOGS_FILE, true);
             BufferedWriter bufferedWriter = new BufferedWriter(writer)) {
            bufferedWriter.write(logEntry);
            bufferedWriter.newLine();
            bufferedWriter.flush();
        } catch (IOException e) {
            System.err.println("Error writing to log file: " + e.getMessage());
        }
    }

    /**
     * Log INFO level message
     */
    public static void info(String message) {
        log("INFO", message);
        System.out.println(message);
    }

    /**
     * Log ERROR level message
     */
    public static void error(String message) {
        log("ERROR", message);
        System.err.println(message);
    }

    /**
     * Log WARNING level message
     */
    public static void warning(String message) {
        log("WARNING", message);
        System.out.println(message);
    }

    /**
     * Log DEBUG level message
     */
    public static void debug(String message) {
        log("DEBUG", message);
    }

    /**
     * Log exception with stack trace
     */
    public static void exception(String message, Exception e) {
        log("EXCEPTION", message + " | " + e.getClass().getSimpleName() + ": " + e.getMessage());
        try (FileWriter writer = new FileWriter(LOGS_FILE, true);
             BufferedWriter bufferedWriter = new BufferedWriter(writer)) {
            StringWriter sw = new StringWriter();
            e.printStackTrace(new PrintWriter(sw));
            bufferedWriter.write(sw.toString());
            bufferedWriter.flush();
        } catch (IOException ex) {
            System.err.println("Error writing exception to log file: " + ex.getMessage());
        }
    }

    /**
     * Log user action (registration, order placement, etc.)
     */
    public static void logAction(String userName, String action, String details) {
        String message = String.format("USER_ACTION: User=[%s], Action=[%s], Details=[%s]", userName, action, details);
        log("ACTION", message);
    }

    /**
     * Clear all logs (for testing)
     */
    public static void clearLogs() {
        try (FileWriter writer = new FileWriter(LOGS_FILE, false)) {
            writer.write("");
            info("Logs cleared");
        } catch (IOException e) {
            error("Error clearing logs: " + e.getMessage());
        }
    }

    /**
     * Display all logs from file
     */
    public static void displayLogs() {
        File file = new File(LOGS_FILE);
        if (!file.exists()) {
            System.out.println("No logs file found.");
            return;
        }

        System.out.println("\n=== APPLICATION LOGS ===");
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            error("Error reading logs: " + e.getMessage());
        }
    }
}
