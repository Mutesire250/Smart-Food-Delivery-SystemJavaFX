# Smart Food Delivery System - Project Structure

## 📂 Complete File Organization

```
Smart Food Delivery System/
│
├── 📁 src/                          [SOURCE CODE - JAVA FILES]
│   ├── Main.java                    Main application entry point
│   ├── Customer.java                Customer class (extends User)
│   ├── Order.java                   Order class with validation
│   ├── Delivery.java                Delivery class
│   ├── Restaurant.java              Restaurant class
│   ├── User.java                    Abstract User class
│   ├── DataPersistence.java         File I/O operations
│   ├── DeliverySystemException.java Base exception class
│   ├── InvalidUserException.java    Custom exception
│   ├── InvalidOrderException.java   Custom exception
│   └── InvalidDeliveryException.java Custom exception
│
├── 📁 bin/                          [COMPILED CODE - CLASS FILES]
│   ├── Main.class
│   ├── Customer.class
│   ├── Order.class
│   ├── Delivery.class
│   ├── Restaurant.class
│   ├── User.class
│   ├── DataPersistence.class
│   ├── DeliverySystemException.class
│   ├── InvalidUserException.class
│   ├── InvalidOrderException.class
│   └── InvalidDeliveryException.class
│
├── 📁 data/                         [DATA FILES - PERSISTENCE]
│   ├── customers.csv                Saved customer data
│   ├── orders.csv                   Saved order data
│   ├── menu.csv                     Restaurant menu data
│   └── deliveries.csv               Delivery records
│
├── 📁 .git/                         [GIT REPOSITORY]
│   └── (Git version control files)
│
├── 📁 .idea/                        [IDE CONFIGURATION]
│   └── (IntelliJ IDEA settings)
│
├── 📁 out/                          [BUILD OUTPUT (OLD)]
│   └── (Can be deleted)
│
├── 🔧 .gitignore                    Git ignore rules
├── 📄 README.md                     Project documentation
├── 📄 FILE_IO_DOCUMENTATION.md      File I/O implementation details
├── 📄 PROJECT_STRUCTURE.md          (THIS FILE)
├── 📄 Smart Food Delivery System.iml IntelliJ project file
└── 📄 example.txt                   Example file
```

---

## 📍 **File Paths Summary**

| Component | Path | Purpose |
|-----------|------|---------|
| **Source Files** | `src/` | All Java source code (.java files) |
| **Compiled Files** | `bin/` | Compiled bytecode (.class files) |
| **Data Storage** | `data/` | CSV files for data persistence |
| **Documentation** | Root | README.md, FILE_IO_DOCUMENTATION.md |

---

## 🏗️ **Directory Breakdown**

### **src/ (Source Code)**
```
Contains all Java source files that you write and edit:
- Main.java              → Entry point of the application
- Customer.java          → Customer management logic
- Order.java             → Order processing logic
- Delivery.java          → Delivery management logic
- Restaurant.java        → Restaurant & menu management
- User.java              → Base user class
- DataPersistence.java   → File I/O operations
- *Exception.java        → Custom exception handling
```

**Use this folder to:**
- Write and edit Java code
- Make changes to functionality
- Commit to Git

---

### **bin/ (Compiled Bytecode)**
```
Contains compiled Java class files:
- *.class files are generated automatically by javac compiler
```

**How it's created:**
```bash
javac -d bin src/*.java
```

**Use this folder to:**
- Run the application: `java -cp bin Main`
- Ignore this in development (auto-generated)

---

### **data/ (Data Persistence Files)**
```
CSV files that store data:
- customers.csv   → Customer records (Name, Email, OrderCount)
- orders.csv      → Order records (OrderID, ItemName, Price, etc.)
- menu.csv        → Menu items (ItemName, Price, Restaurant)
- deliveries.csv  → Delivery records (Location, Status, etc.)
```

**Created by:** DataPersistence.java  
**Purpose:** Store data between application sessions

---

## 🚀 **How to Compile and Run**

### **Compile (Source → Binary)**
```bash
cd "c:\Users\user\IdeaProjects\Smart Food Delivery System"
javac -d bin src/*.java
```
This reads all `.java` files from `src/` and creates `.class` files in `bin/`

### **Run the Application**
```bash
cd bin
java Main
```

---

## 📊 **File Count Summary**

| Type | Count | Location |
|------|-------|----------|
| Java Source Files (.java) | 11 | `src/` |
| Compiled Classes (.class) | 11 | `bin/` |
| Data Files (.csv) | 3-4 | `data/` |
| Documentation Files | 3 | Root |

---

## 🔄 **Development Workflow**

```
1. Edit code in src/
   └─> Main.java, Customer.java, etc.

2. Compile
   └─> javac -d bin src/*.java

3. Run
   └─> java -cp bin Main

4. Data is auto-saved to data/
   └─> customers.csv, orders.csv, etc.

5. Commit to Git
   └─> git add src/ (source files only!)
   └─> git commit -m "message"
   └─> git push
```

---

## 📌 **What NOT to Commit to Git**

- `bin/` folder (auto-generated .class files)
- `data/` folder (user-generated data)
- `.class` files (anywhere)
- `out/` folder (old build output)

✅ **What TO Commit to Git**
- `src/` folder (all source code)
- Documentation files
- Configuration files

---

## 🎯 **Key Takeaways**

- **src/** = Where you write code  
- **bin/** = Where compiled code goes (auto-generated)
- **data/** = Where user data is saved (CSV files)
- **Root** = Documentation and config files  

✅ **Clean Structure = Better Development!**
