# FreshMart - Online Grocery Shopping System

A JavaFX Maven application simulating an online grocery marketplace where sellers can list products and buyers can browse and purchase them.

---

## Project Overview

FreshMart is a desktop application built with JavaFX that connects buyers and sellers in a grocery marketplace. Users can create accounts, log in, and interact with the system based on their role.

---

## Features

### Authentication
- User registration with email validation (must contain @ and .)
- Secure login system
- Role-based access: Buyer or Seller
- Accounts saved to file and persist across sessions

### Seller Features
- Add products with name, price, and stock quantity
- Remove products from inventory
- View all products in the marketplace
- Products are linked to the seller who added them
- Quick stats showing total products in inventory

### Buyer Features
- Browse all available products
- Purchase products by name and quantity
- Search for specific products
- Sort products alphabetically
- View personal purchase history
- Transactions logged to file

---

## Project Structure
src/main/java/org/example/shoppingsystem/
├── backend/
│   ├── model/
│   │   ├── User.java
│   │   ├── Buyer.java
│   │   ├── Seller.java
│   │   ├── Product.java
│   │   └── Account.java
│   ├── exception/
│   │   ├── InsufficientFundsException.java
│   │   └── StockException.java
│   ├── service/
│   │   ├── Order.java
│   │   ├── MarketplaceManager.java
│   │   └── AccountManager.java
├── util/
│   └── FileHandler.java
└── ui/
├── Launcher.java
├── MainApp.java
├── CartCanvas.java
└── controller/
├── LoginController.java
├── BuyerController.java
└── SellerController.java
src/main/resources/org/example/shoppingsystem/
├── login-view.fxml
├── buyer-view.fxml
└── seller-view.fxml

---

## OOP Concepts Used

| Concept | Where Used |
|---|---|
| Inheritance | Buyer and Seller extend User |
| Abstraction | User is an abstract class |
| Encapsulation | Private fields with getters and setters |
| Polymorphism | identifyRole() method overridden in Buyer and Seller |
| Generics | Collections use typed generics |
| Exception Handling | InsufficientFundsException, StockException |
| File I/O | Inventory, accounts and transactions saved to files |

---

## Technologies Used

- Java 17
- JavaFX 21
- Maven
- IntelliJ IDEA

---

## How to Run

1. Clone the repository
2. Open in IntelliJ IDEA
3. Make sure Java 17 and JavaFX 21 are configured
4. Run `Launcher.java`

Or via Maven:
```bash
mvn javafx:run
```

---

## Data Files

| File | Purpose |
|---|---|
| `accounts.txt` | Stores registered user accounts |
| `inventory.txt` | Stores product inventory |
| `transactions.txt` | Logs all purchase transactions |

---

## How to Use

### As a Seller
1. Open the app
2. Click Sign up here
3. Enter your name, email, password
4. Select Seller as your role
5. Click Create Account
6. Login with your credentials
7. Add products using the form on the left
8. View all inventory on the right

### As a Buyer
1. Open the app
2. Click Sign up here
3. Enter your name, email, password
4. Select Buyer as your role
5. Click Create Account
6. Login with your credentials
7. Browse available products in the center panel
8. Enter product name and quantity then click Place Order
9. View your purchase history on the right

---

## Author

UWIRINGIYIMANA NTAMAKEMWA OLIVE

Developed as Week 3 Assignment