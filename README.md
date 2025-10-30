# 💳 Banking System (Java + MySQL)

A simple **console-based Banking System** built using **Java**, **JDBC**, and **MySQL**.  
This project allows users to register, log in, open bank accounts, and perform core banking operations like debit, credit, transfer, and balance check.

---

## 🚀 Features

- 🔐 **User Registration & Login**
- 🏦 **Open New Bank Account**
- 💸 **Credit & Debit Money**
- 🔁 **Transfer Money Between Accounts**
- 💰 **Check Account Balance**
- ✅ **Input Validation & Security Pin Verification**
- 🧩 **Modular Design (4 Classes: `BankingApp`, `User`, `Accounts`, `AccountManager`)**
- 💾 **MySQL Database Integration using JDBC**

---


---

## 🧰 Tech Stack

| Component | Technology                                        |
|-----------|---------------------------------------------------|
| Language  | Java 17+                                          |
| Database  | MySQL 8.0+                                        |
| Connector | MySQL JDBC Driver (`mysql-connector-j-8.x.x.jar`) |

---

## ⚙️ Setup Instructions

### 1️⃣ Install Prerequisites

Ensure you have the following installed:
- [Java JDK 17+](https://www.oracle.com/java/technologies/javase-downloads.html)
- [MySQL Server 8+](https://dev.mysql.com/downloads/)
- MySQL JDBC Connector JAR (`mysql-connector-j-8.x.x.jar`)

---

### 2️⃣ Create Database and Tables

Open MySQL and run the following SQL script:

```sql
CREATE DATABASE banking_system;
USE banking_system;

CREATE TABLE User (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL
);

CREATE TABLE Accounts (
    account_number BIGINT PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    balance DOUBLE NOT NULL DEFAULT 0,
    security_pin VARCHAR(10) NOT NULL,
    FOREIGN KEY (email) REFERENCES User(email)
);
```

## 🧮 How It Works
🧑‍💼 User Flow

1. Register with full name, email, and password.

2. Login using email and password.

3. If no account exists → create one with a balance and security PIN.

4. Perform transactions:

5. Credit → Add money to your account.

6. Debit → Withdraw money.

7. Transfer → Send money to another account.

8. Check Balance → View current balance.


## 🔒 Security Recommendations

- Hash passwords using SHA-256 before storing them.

- Avoid using root MySQL user in production — create a dedicated DB user.

- Always close database connections after use (use try-with-resources).

## 📚 Future Enhancements

- 🧾 Transaction History Table

- 🔄 Password Reset

- 🌐 GUI with JavaFX or Swing

- 📱 REST API version using Spring Boot

## 👨‍💻 Author

- Rohit 
- 📧 Email: sawleroha11@gmail.com

## 💼 Role: Java Developer (JDBC, MySQL, OOP)

