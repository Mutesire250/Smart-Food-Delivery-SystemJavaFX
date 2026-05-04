package com.fooddelivery.ui;

import com.fooddelivery.controller.FoodDeliveryController;
import com.fooddelivery.logger.AppLogger;
import com.fooddelivery.model.Order;
import com.fooddelivery.model.Delivery;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Main JavaFX Application - Food Delivery System
 */
public class FoodDeliveryApp extends Application {
    private FoodDeliveryController controller;
    private BorderPane root;
    private Label statusLabel;
    private Label currentUserLabel;

    @Override
    public void start(Stage primaryStage) {
        try {
            controller = new FoodDeliveryController();
            AppLogger.info("=== Application Started ===");
            
            root = new BorderPane();
            root.setStyle("-fx-font-family: 'Arial'; -fx-font-size: 11;");

            // Top: Menu Bar
            root.setTop(createMenuBar(primaryStage));

            // Center: Login/Main View
            root.setCenter(createLoginScene());

            // Bottom: Status Bar
            root.setBottom(createStatusBar());

            Scene scene = new Scene(root, 900, 600);
            primaryStage.setTitle("Smart Food Delivery System - JavaFX");
            primaryStage.setScene(scene);
            primaryStage.show();

        } catch (Exception e) {
            AppLogger.exception("Failed to start application", e);
            showErrorAlert("Application Error", e.getMessage());
        }
    }

    /**
     * Create menu bar
     */
    private MenuBar createMenuBar(Stage stage) {
        MenuBar menuBar = new MenuBar();
        
        Menu fileMenu = new Menu("File");
        MenuItem exitItem = new MenuItem("Exit");
        exitItem.setOnAction(e -> {
            AppLogger.info("=== Application Closed ===");
            stage.close();
        });
        fileMenu.getItems().add(exitItem);

        Menu viewMenu = new Menu("View");
        MenuItem statsItem = new MenuItem("View Statistics");
        statsItem.setOnAction(e -> showStatsDialog());
        MenuItem logsItem = new MenuItem("View Logs");
        logsItem.setOnAction(e -> AppLogger.displayLogs());
        viewMenu.getItems().addAll(statsItem, new SeparatorMenuItem(), logsItem);

        Menu helpMenu = new Menu("Help");
        MenuItem aboutItem = new MenuItem("About");
        aboutItem.setOnAction(e -> showAboutDialog());
        helpMenu.getItems().add(aboutItem);

        menuBar.getMenus().addAll(fileMenu, viewMenu, helpMenu);
        return menuBar;
    }

    /**
     * Create login scene
     */
    private VBox createLoginScene() {
        VBox vbox = new VBox(15);
        vbox.setPadding(new Insets(20));
        vbox.setStyle("-fx-border-color: #e0e0e0; -fx-border-width: 1;");

        Label titleLabel = new Label("Welcome to Smart Food Delivery System");
        titleLabel.setStyle("-fx-font-size: 18; -fx-font-weight: bold;");

        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField();
        emailField.setPromptText("Enter your email");
        emailField.setStyle("-fx-padding: 8;");

        Label nameLabel = new Label("Name (for new customer):");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter your name");
        nameField.setStyle("-fx-padding: 8;");

        HBox buttonBox = new HBox(10);
        buttonBox.setPadding(new Insets(10, 0, 0, 0));

        Button loginBtn = new Button("Login");
        loginBtn.setPrefWidth(100);
        loginBtn.setStyle("-fx-padding: 8; -fx-font-size: 12;");
        loginBtn.setOnAction(e -> {
            String email = emailField.getText().trim();
            if (email.isEmpty()) {
                showErrorAlert("Error", "Please enter email");
                return;
            }
            if (controller.loginCustomer(email)) {
                statusLabel.setText("Logged in as: " + email);
                currentUserLabel.setText(controller.getCurrentCustomer().getName());
                root.setCenter(createMainMenuScene());
            } else {
                showErrorAlert("Login Failed", "Customer not found. Please register first.");
            }
        });

        Button registerBtn = new Button("Register");
        registerBtn.setPrefWidth(100);
        registerBtn.setStyle("-fx-padding: 8; -fx-font-size: 12;");
        registerBtn.setOnAction(e -> {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            if (name.isEmpty() || email.isEmpty()) {
                showErrorAlert("Error", "Please fill all fields");
                return;
            }
            if (controller.registerCustomer(name, email)) {
                showInfoAlert("Success", "Registration successful! Please login.");
                emailField.clear();
                nameField.clear();
            } else {
                showErrorAlert("Registration Failed", "Please try again");
            }
        });

        buttonBox.getChildren().addAll(loginBtn, registerBtn);

        vbox.getChildren().addAll(
                titleLabel,
                new Separator(),
                nameLabel, nameField,
                emailLabel, emailField,
                buttonBox
        );

        return vbox;
    }

    /**
     * Create main menu scene (after login)
     */
    private VBox createMainMenuScene() {
        VBox vbox = new VBox(15);
        vbox.setPadding(new Insets(20));

        Label welcomeLabel = new Label("Welcome, " + controller.getCurrentCustomer().getName() + "!");
        welcomeLabel.setStyle("-fx-font-size: 16; -fx-font-weight: bold;");

        VBox menuBox = new VBox(10);
        menuBox.setStyle("-fx-border-color: #e0e0e0; -fx-border-width: 1; -fx-padding: 15;");

        Button placeOrderBtn = new Button("Place Order");
        placeOrderBtn.setPrefWidth(200);
        placeOrderBtn.setStyle("-fx-padding: 10; -fx-font-size: 12;");
        placeOrderBtn.setOnAction(e -> root.setCenter(createOrderScene()));

        Button viewOrdersBtn = new Button("View My Orders");
        viewOrdersBtn.setPrefWidth(200);
        viewOrdersBtn.setStyle("-fx-padding: 10; -fx-font-size: 12;");
        viewOrdersBtn.setOnAction(e -> root.setCenter(createOrderHistoryScene()));

        Button deliveryBtn = new Button("Create Delivery");
        deliveryBtn.setPrefWidth(200);
        deliveryBtn.setStyle("-fx-padding: 10; -fx-font-size: 12;");
        deliveryBtn.setOnAction(e -> root.setCenter(createDeliveryScene()));

        Button logoutBtn = new Button("Logout");
        logoutBtn.setPrefWidth(200);
        logoutBtn.setStyle("-fx-padding: 10; -fx-font-size: 12; -fx-text-fill: white; -fx-background-color: #ff6b6b;");
        logoutBtn.setOnAction(e -> {
            controller.logoutCustomer();
            statusLabel.setText("Status: Not logged in");
            currentUserLabel.setText("N/A");
            root.setCenter(createLoginScene());
        });

        menuBox.getChildren().addAll(placeOrderBtn, viewOrdersBtn, deliveryBtn, logoutBtn);

        vbox.getChildren().addAll(welcomeLabel, new Separator(), menuBox);
        return vbox;
    }

    /**
     * Create order placement scene
     */
    private VBox createOrderScene() {
        VBox vbox = new VBox(15);
        vbox.setPadding(new Insets(20));

        Label titleLabel = new Label("Place Order");
        titleLabel.setStyle("-fx-font-size: 16; -fx-font-weight: bold;");

        ComboBox<String> menuCombo = new ComboBox<>();
        menuCombo.getItems().addAll(controller.getMenuItems().keySet());
        menuCombo.setPromptText("Select item");
        menuCombo.setPrefWidth(200);

        Spinner<Integer> quantitySpinner = new Spinner<>(1, 100, 1);
        quantitySpinner.setPrefWidth(100);

        Label priceLabel = new Label("Price: $0.00");
        menuCombo.setOnAction(e -> {
            String item = menuCombo.getValue();
            if (item != null) {
                Double price = controller.getMenuItems().get(item);
                priceLabel.setText("Price: $" + String.format("%.2f", price * quantitySpinner.getValue()));
            }
        });

        quantitySpinner.valueProperty().addListener((obs, old, newVal) -> {
            String item = menuCombo.getValue();
            if (item != null) {
                Double price = controller.getMenuItems().get(item);
                priceLabel.setText("Price: $" + String.format("%.2f", price * newVal));
            }
        });

        Button orderBtn = new Button("Place Order");
        orderBtn.setStyle("-fx-padding: 10; -fx-font-size: 12;");
        orderBtn.setOnAction(e -> {
            String item = menuCombo.getValue();
            if (item == null) {
                showErrorAlert("Error", "Please select an item");
                return;
            }
            int quantity = quantitySpinner.getValue();
            Order order = controller.placeOrder(item, quantity);
            if (order != null) {
                showInfoAlert("Success", "Order placed!\n" + order);
                root.setCenter(createMainMenuScene());
            } else {
                showErrorAlert("Error", "Failed to place order");
            }
        });

        Button backBtn = new Button("Back");
        backBtn.setStyle("-fx-padding: 10; -fx-font-size: 12;");
        backBtn.setOnAction(e -> root.setCenter(createMainMenuScene()));

        HBox buttonBox = new HBox(10);
        buttonBox.getChildren().addAll(orderBtn, backBtn);

        vbox.getChildren().addAll(
                titleLabel,
                new Separator(),
                new Label("Select Item:"), menuCombo,
                new Label("Quantity:"), quantitySpinner,
                priceLabel,
                buttonBox
        );

        return vbox;
    }

    /**
     * Create order history scene
     */
    private VBox createOrderHistoryScene() {
        VBox vbox = new VBox(15);
        vbox.setPadding(new Insets(20));

        Label titleLabel = new Label("My Orders");
        titleLabel.setStyle("-fx-font-size: 16; -fx-font-weight: bold;");

        ListView<String> ordersList = new ListView<>();
        for (Order order : controller.getCurrentCustomerOrders()) {
            ordersList.getItems().add(order.toString());
        }

        Label totalLabel = new Label("Total Spent: $" + String.format("%.2f", controller.getCurrentCustomerTotal()));
        totalLabel.setStyle("-fx-font-size: 12; -fx-font-weight: bold;");

        Button backBtn = new Button("Back");
        backBtn.setStyle("-fx-padding: 10; -fx-font-size: 12;");
        backBtn.setOnAction(e -> root.setCenter(createMainMenuScene()));

        vbox.getChildren().addAll(titleLabel, new Separator(), ordersList, totalLabel, backBtn);
        return vbox;
    }

    /**
     * Create delivery scene
     */
    private VBox createDeliveryScene() {
        VBox vbox = new VBox(15);
        vbox.setPadding(new Insets(20));

        Label titleLabel = new Label("Create Delivery");
        titleLabel.setStyle("-fx-font-size: 16; -fx-font-weight: bold;");

        java.util.List<Order> orders = controller.getCurrentCustomerOrders();
        if (orders.isEmpty()) {
            Label noOrdersLabel = new Label("No orders to deliver");
            Button backBtn = new Button("Back");
            backBtn.setOnAction(e -> root.setCenter(createMainMenuScene()));
            vbox.getChildren().addAll(titleLabel, noOrdersLabel, backBtn);
            return vbox;
        }

        ComboBox<Order> orderCombo = new ComboBox<>();
        orderCombo.getItems().addAll(orders);
        orderCombo.setPromptText("Select order");

        TextField locationField = new TextField();
        locationField.setPromptText("Enter delivery location");

        Button deliveryBtn = new Button("Create Delivery");
        deliveryBtn.setStyle("-fx-padding: 10; -fx-font-size: 12;");
        deliveryBtn.setOnAction(e -> {
            Order order = orderCombo.getValue();
            String location = locationField.getText().trim();
            if (order == null || location.isEmpty()) {
                showErrorAlert("Error", "Please fill all fields");
                return;
            }
            Delivery delivery = controller.createDelivery(order, location);
            if (delivery != null) {
                showInfoAlert("Success", "Delivery created!\n" + delivery);
                root.setCenter(createMainMenuScene());
            } else {
                showErrorAlert("Error", "Failed to create delivery");
            }
        });

        Button backBtn = new Button("Back");
        backBtn.setStyle("-fx-padding: 10; -fx-font-size: 12;");
        backBtn.setOnAction(e -> root.setCenter(createMainMenuScene()));

        HBox buttonBox = new HBox(10);
        buttonBox.getChildren().addAll(deliveryBtn, backBtn);

        vbox.getChildren().addAll(
                titleLabel,
                new Separator(),
                new Label("Select Order:"), orderCombo,
                new Label("Location:"), locationField,
                buttonBox
        );

        return vbox;
    }

    /**
     * Create status bar
     */
    private HBox createStatusBar() {
        HBox hbox = new HBox(20);
        hbox.setPadding(new Insets(10));
        hbox.setStyle("-fx-border-color: #cccccc; -fx-border-width: 1 0 0 0; -fx-background-color: #f5f5f5;");

        statusLabel = new Label("Status: Not logged in");
        currentUserLabel = new Label("Current User: N/A");

        hbox.getChildren().addAll(statusLabel, new Separator(), currentUserLabel);
        return hbox;
    }

    /**
     * Show info alert
     */
    private void showInfoAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Show error alert
     */
    private void showErrorAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Show statistics dialog
     */
    private void showStatsDialog() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("System Statistics");
        alert.setHeaderText(null);
        alert.setContentText(controller.getSystemStats());
        alert.showAndWait();
    }

    /**
     * Show about dialog
     */
    private void showAboutDialog() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About");
        alert.setHeaderText(null);
        alert.setContentText("Smart Food Delivery System\nVersion 2.0 - JavaFX Edition\n\nWith logging and inventory management");
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
