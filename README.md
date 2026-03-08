# 🛒 Online Shop Product System

A simple **Object-Oriented Programming (OOP)** project in Java that simulates a product management system for an online shop.

---

## 📌 Features

| Feature | Description |
|---|---|
| ➕ Add Stock | Increase the available stock of a product |
| 💸 Sell Product | Reduce stock when a product is sold |
| 📋 Display Details | Print full product information |
| 🏷️ Apply Discount | Apply a percentage discount to product price |
| ✅ Check Availability | Check if enough stock is available |

---

## 📁 Project Structure

```
Online-Shop-Product-System/
├── Product.java   # OOP class — fields, constructor, and all methods
├── Main.java      # Demo application — runs all features
└── README.md      # Project documentation
```

---

## 🧱 Class Design — `Product.java`

### Fields (private)

```java
private String productId;
private String productName;
private double price;
private int    stock;
private String category;
```

### Methods

```java
void    addStock(int quantity)          // Add units to stock
void    sellProduct(int quantity)       // Sell units (with stock guard)
void    displayDetails()                // Print product info
void    applyDiscount(double percent)   // Apply % discount to price
boolean isStockAvailable(int quantity)  // Check if enough stock exists
boolean isStockAvailable()             // Check if any stock exists
```

---

## ▶️ How to Run

### Prerequisites
- Java JDK 8 or higher installed
- Command Prompt or terminal

### Steps

```bash
# 1. Clone the repository
git clone https://github.com/drameibrahimati24-sketch/Online-Shop-Product-System.git

# 2. Navigate into the folder
cd Online-Shop-Product-System

# 3. Compile
javac Product.java Main.java

# 4. Run
java Main
```

---

## 💻 Sample Output

```
=========================================
   ONLINE SHOP PRODUCT SYSTEM  (OOP)
=========================================

>>> Initial Product Details

╔══════════════════════════════════════╗
║         PRODUCT DETAILS              ║
╠══════════════════════════════════════╣
║  ID       : PRD-001                 ║
║  Name     : Gaming Laptop           ║
║  Price    : Rp 15000000.00          ║
║  Stock    : 10                      ║
║  Category : Electronics             ║
╚══════════════════════════════════════╝

>>> Adding Stock
[STOCK]  Added 5 unit(s) to 'Gaming Laptop'. New stock: 15

>>> Checking Stock Availability
  Need 3 Gaming Laptop(s)? --> AVAILABLE
  Need 50 Casual T-Shirt(s)? --> NOT AVAILABLE

>>> Applying Discounts
[DISC]   10.0% discount applied to 'Gaming Laptop'. Rp 15000000.00 -> Rp 13500000.00

>>> Selling Products
[SOLD]   2 unit(s) of 'Gaming Laptop' sold. Total: Rp 27000000.00 | Remaining stock: 13
[ERROR] Cannot sell 50 unit(s) of 'Casual T-Shirt'. Only 22 in stock.
```

---

## 🧠 OOP Concepts Used

- **Encapsulation** — All fields are `private`, accessed via getters
- **Constructor** — Initializes product with all required fields
- **Methods** — Each feature is encapsulated in its own method
- **Input Validation** — Guards against invalid quantities and discounts

---

## 👤 Author

**Ibrahim Rati** — [@drameibrahimati24-sketch](https://github.com/drameibrahimati24-sketch)
