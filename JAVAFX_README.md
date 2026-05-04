# Smart Food Delivery System - JavaFX Version

A complete JavaFX GUI application integrated with the backend food delivery system featuring logging, inventory management, and data persistence.

## Project Structure

```
src/main/java/com/fooddelivery/
├── ui/                    # JavaFX UI Components
│   └── FoodDeliveryApp.java
├── controller/            # Business Logic Bridge
│   └── FoodDeliveryController.java
├── model/                 # Backend Models
│   ├── User.java
│   ├── Customer.java
│   ├── Order.java
│   ├── Delivery.java
│   ├── Restaurant.java
│   ├── Inventory.java
│   └── DataPersistence.java
├── exception/             # Custom Exceptions
│   ├── DeliverySystemException.java
│   ├── InvalidUserException.java
│   ├── InvalidOrderException.java
│   └── InvalidDeliveryException.java
├── logger/                # Logging System
│   └── AppLogger.java
└── components/            # Custom UI Components (future)
```

## Key Features

### 1. **User Management**
- Register new customers
- Login/Logout functionality
- Customer profile management

### 2. **Order Management**
- Browse menu items (loaded from inventory.txt)
- Place orders with quantity selection
- View order history
- Track total spending

### 3. **Delivery Management**
- Create deliveries for placed orders
- Track delivery status
- View delivery information

### 4. **Logging System**
- All user actions logged to `logs.txt`
- Exception tracking and reporting
- Action logging (login, registration, orders, etc.)
- View logs from UI menu

### 5. **Inventory Management**
- Load menu items from `inventory.txt`
- Dynamic menu management
- Add/remove items from inventory

### 6. **Data Persistence**
- Customer data saved to `data/customers.csv`
- Order data saved to `data/orders.csv`
- Auto-load previous customers and orders

## Building and Running

### Prerequisites
- Java 11 or higher
- Maven 3.6+

### Compile
```bash
mvn clean compile
```

### Run
```bash
mvn javafx:run
```

### Package
```bash
mvn clean package
```

## Features Implemented

✅ **JavaFX Maven Setup** - Proper pom.xml with dependencies  
✅ **Clean UI Layer** - No business logic in UI  
✅ **Backend Integration** - OOP, Generics, Collections, Exceptions, File I/O  
✅ **Controller Pattern** - Bridge between UI and backend  
✅ **Logging Mechanism** - Comprehensive logging to logs.txt  
✅ **Thread Safety** - JavaFX Application Thread aware  
✅ **Inventory System** - Reads from inventory.txt  
✅ **Statistics** - Real-time system statistics  

## File Locations

| File | Purpose |
|------|---------|
| `inventory.txt` | Menu items and prices |
| `logs.txt` | Application logs (auto-created) |
| `data/customers.csv` | Customer persistence |
| `data/orders.csv` | Order persistence |
| `data/menu.csv` | Menu backups |

## UI Workflows

### Customer Registration & Login
1. Application starts with login screen
2. Enter name and email to register
3. Enter email to login
4. Access main menu

### Placing Orders
1. Click "Place Order"
2. Select item from menu
3. Set quantity
4. Confirm order
5. Order saved automatically

### Tracking Deliveries
1. Click "Create Delivery"
2. Select order
3. Enter delivery location
4. Delivery created and tracked

## Logging

All actions are logged with timestamps:
```
[2024-05-04 10:30:15] INFO - FoodDeliveryController initialized
[2024-05-04 10:30:22] ACTION - USER_ACTION: User=[John], Action=[REGISTER], Details=[Email: john@example.com]
[2024-05-04 10:30:30] ACTION - USER_ACTION: User=[John], Action=[LOGIN], Details=[Email: john@example.com]
[2024-05-04 10:30:45] ACTION - USER_ACTION: User=[John], Action=[PLACE_ORDER], Details=[2x Pizza @ $25.98]
```

## Error Handling

- All exceptions are logged
- User-friendly error messages via dialogs
- Graceful handling of invalid inputs
- Comprehensive validation

## Future Enhancements

- 📊 Advanced reporting dashboard
- 🔐 Password-based authentication
- 📱 Mobile app integration
- 💳 Payment gateway integration
- 📍 Real-time GPS tracking
- 🔔 Push notifications
- 🗄️ Database migration (SQL)

## GitHub Repository

**Branch:** `javafx`  
- Full Maven project structure
- JavaFX UI with controller pattern
- Logging and inventory management
- Clean separation of concerns

## Submission Checklist

✅ Fully working Maven JavaFX project  
✅ Clean separation of UI, backend, controller  
✅ Proper integration between layers  
✅ Exception handling visible through UI  
✅ Proper folder structure (/ui, /controller, /model, /logger)  
✅ Logging mechanism (logs.txt)  
✅ Inventory management (inventory.txt)  
✅ GitHub repository with javafx branch
