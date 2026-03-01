# 🏧 ATM Management System

A fully functional **ATM (Automated Teller Machine) Management System** built with **Java Swing** for the GUI and **MySQL** as the backend database. This desktop application simulates real-world ATM operations including account creation, PIN management, deposits, withdrawals, and transaction history.

---

## 📋 Table of Contents

- [Purpose & Learning Goals](#-purpose--learning-goals)
- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Project Structure](#-project-structure)
- [Database Schema](#-database-schema)
- [Prerequisites](#-prerequisites)
- [Installation & Setup](#-installation--setup)
- [Running the Application](#-running-the-application)
- [Application Flow](#-application-flow)
- [Security](#-security)
- [Screenshots / Screens Overview](#-screenshots--screens-overview)
- [Known Limitations](#-known-limitations)
- [Future Improvements](#-future-improvements)
- [License](#-license)

---

## 🎯 Purpose & Learning Goals

This project was built as a **hands-on learning exercise** to understand core Java development concepts, particularly how a Java desktop application interacts with a relational database. It was developed using **Apache NetBeans IDE**.

Key learning objectives achieved through this project:

- **Java Swing GUI development** — Building forms, buttons, layouts, and event listeners using `JFrame`, `JButton`, `JTextField`, `JPasswordField`, and `ActionListener`.
- **JDBC & MySQL integration** — Connecting a Java application to a MySQL database using `DriverManager`, executing queries via `PreparedStatement`, and processing results with `ResultSet`.
- **Database design** — Designing a normalized relational schema with multiple tables, primary keys, foreign keys, and constraints.
- **Atomic transactions** — Using `setAutoCommit(false)` and `commit()` to ensure data consistency during multi-step operations like deposits and withdrawals.
- **Basic security practices** — Hashing sensitive data (PINs) with SHA-256 before storing them, and using prepared statements to prevent SQL injection.
- **Multi-screen application flow** — Managing navigation between multiple `JFrame` windows to simulate a real-world ATM workflow.

---

## ✨ Features

| Feature              | Description                                                                 |
|----------------------|-----------------------------------------------------------------------------|
| 🔐 **Secure Login**     | Card number + 4-digit PIN authentication with SHA-256 hashing              |
| 📝 **Account Registration** | 3-step sign-up form collecting personal, additional, and account details |
| 💰 **Deposit**          | Deposit any amount into your account with instant balance update           |
| 💸 **Withdraw**         | Custom amount withdrawal with balance validation                           |
| ⚡ **Fast Cash**         | Quick withdrawal with preset amounts (₹100, ₹500, ₹1000, ₹2000, ₹5000, ₹10000) |
| 📊 **Mini Statement**   | View last 10 transactions with masked card number display                  |
| 🔎 **Balance Enquiry**  | Check account balance securely with PIN verification                       |
| 🔑 **PIN Change**       | Change your 4-digit PIN after authentication                               |
| 🆘 **Forgot PIN**       | Reset PIN by verifying registered phone number                             |

---

## 🛠 Tech Stack

| Layer        | Technology              |
|--------------|-------------------------|
| Language     | Java (JDK 8+)           |
| GUI          | Java Swing              |
| Database     | MySQL 8+                |
| DB Driver    | JDBC (MySQL Connector/J)|
| Hashing      | SHA-256 (via `java.security.MessageDigest`) |
| IDE          | Apache NetBeans         |

---

## 📁 Project Structure

```
bank.management.system/
│
├── Login.java               # Entry point — card + PIN login screen
├── SignUpOne.java           # Registration Step 1 — personal details
├── SignUpTwo.java           # Registration Step 2 — additional details
├── SignUpThree.java         # Registration Step 3 — account type selection
│
├── Transactions.java        # Main dashboard after login
│
├── Deposit.java             # Deposit money
├── Withdraw.java            # Custom amount withdrawal
├── FastCash.java            # Quick preset-amount withdrawal
├── BalanceEnquiry.java      # Check balance with PIN
├── MiniStatement.java       # Last 10 transactions view
│
├── PinChange.java           # Change PIN (logged-in user)
├── ForgotPin.java           # Forgot PIN — phone verification
├── ResetPin.java            # Reset PIN after verification
│
├── DBConnection.java        # MySQL database connection utility
├── PasswordUtil.java        # SHA-256 PIN hashing utility
│
└── icons/
    ├── bankbg.jpg           # Background image for login screen
    └── bankicon.png         # Bank logo/icon
```

---

## 🗄 Database Schema

The application uses a MySQL database named `atmmanagementsystem` with the following tables:

### `users`
Stores core personal information collected during sign-up.

| Column          | Type         | Description              |
|-----------------|--------------|--------------------------|
| form_no         | VARCHAR(10)  | Primary key (random ID)  |
| name            | VARCHAR(50)  | Full name                |
| father_name     | VARCHAR(50)  | Father's name            |
| dob             | DATE         | Date of birth            |
| gender          | VARCHAR(10)  | Gender                   |
| email           | VARCHAR(50)  | Email address            |
| phone           | VARCHAR(15)  | Registered phone number  |
| marital_status  | VARCHAR(20)  | Marital status           |
| address         | VARCHAR(100) | Residential address      |
| city            | VARCHAR(50)  | City                     |
| state           | VARCHAR(50)  | State                    |
| pincode         | VARCHAR(10)  | Postal code              |

### `additional_details`
Stores supplementary KYC information.

| Column           | Type        | Description                |
|------------------|-------------|----------------------------|
| form_no          | VARCHAR(10) | FK → users.form_no         |
| religion         | VARCHAR(30) | Religion                   |
| category         | VARCHAR(30) | Social category            |
| income           | BIGINT      | Annual income              |
| qualification    | VARCHAR(50) | Educational qualification  |
| occupation       | VARCHAR(50) | Occupation                 |
| senior_citizen   | BOOLEAN     | Senior citizen flag        |
| existing_account | BOOLEAN     | Pre-existing account flag  |
| pan_no           | VARCHAR(20) | PAN number                 |
| aadhar_no        | VARCHAR(20) | Aadhar number              |

### `accounts`
Stores account and card information.

| Column       | Type         | Description                              |
|--------------|--------------|------------------------------------------|
| card_number  | VARCHAR(20)  | Primary key — auto-generated 16-digit number |
| form_no      | VARCHAR(10)  | FK → users.form_no                       |
| account_type | VARCHAR(20)  | Saving or Current                        |
| pin_hash     | VARCHAR(255) | SHA-256 hashed PIN                       |
| balance      | BIGINT       | Current balance (default: 0)             |
| created_at   | TIMESTAMP    | Account creation timestamp               |

### `transactions`
Logs all deposit and withdrawal transactions.

| Column           | Type        | Description                          |
|------------------|-------------|--------------------------------------|
| id               | INT (AI)    | Auto-increment primary key           |
| card_number      | VARCHAR(20) | FK → accounts.card_number            |
| transaction_type | VARCHAR(20) | `DEPOSIT` or `WITHDRAW`              |
| amount           | BIGINT      | Transaction amount                   |
| transaction_time | TIMESTAMP   | Auto-recorded transaction timestamp  |

---

## ✅ Prerequisites

Before running this project, ensure you have the following installed:

- **Java JDK 8 or higher** — [Download here](https://www.oracle.com/java/technologies/downloads/)
- **MySQL Server 8.0+** — [Download here](https://dev.mysql.com/downloads/mysql/)
- **MySQL Connector/J (JDBC Driver)** — [Download here](https://dev.mysql.com/downloads/connector/j/)
- **Apache NetBeans IDE** (used to build this project) or IntelliJ IDEA / Eclipse

---

## 🚀 Installation & Setup

### 1. Clone the Repository

```bash
git clone https://github.com/deepanshu-chaurasia29/atm-management-system.git
cd atm-management-system
```

### 2. Set Up the Database

Open MySQL Workbench or your preferred MySQL client and run the provided SQL script:

```bash
mysql -u root -p < sqlcode_version2.sql
```

Or paste the contents of `sqlcode_version2.sql` directly into your MySQL client. This will:
- Create the `atmmanagementsystem` database
- Create all four required tables (`users`, `additional_details`, `accounts`, `transactions`)

### 3. Configure Database Credentials

Open `DBConnection.java` and update the credentials to match your local MySQL setup:

```java
private static final String URL = "jdbc:mysql://localhost:3306/atmmanagementsystem";
private static final String USER = "root";
private static final String PASSWORD = "your_password_here";  // ← Update this
```

> ⚠️ **Security Note:** Never commit real credentials to version control. Consider using environment variables or a `.properties` config file.

### 4. Add MySQL JDBC Driver to Classpath

Add the `mysql-connector-j-x.x.x.jar` to your project's build path:

- **IntelliJ IDEA:** `File → Project Structure → Libraries → + → JAR`
- **Eclipse:** `Right-click project → Build Path → Add External Archives`

### 5. Add Icon Assets

Ensure the following image files exist in your `icons/` resource directory:

```
src/
└── icons/
    ├── bankbg.jpg
    └── bankicon.png
```

---

## ▶️ Running the Application

Run the `Login.java` class as the main entry point:

```bash
# Using command line (from project root)
javac -cp .;mysql-connector-j.jar bank/management/system/*.java
java -cp .;mysql-connector-j.jar bank.management.system.Login
```

Or simply **run `Login.java`** directly from your IDE.

---

## 🔄 Application Flow

```
Login Screen
    ├── [New User] → SignUpOne → SignUpTwo → SignUpThree → Account Created → Login
    ├── [Forgot PIN] → ForgotPin (card + phone verify) → ResetPin → Login
    └── [Login] → Transactions Dashboard
                        ├── Deposit
                        ├── Cash Withdraw
                        ├── Fast Cash
                        ├── Mini Statement
                        ├── PIN Change
                        ├── Balance Enquiry
                        └── Exit
```

---

## 🔒 Security

- **PIN Hashing:** All PINs are hashed using **SHA-256** before being stored in the database. Plain-text PINs are never persisted.
- **Prepared Statements:** All database queries use `PreparedStatement` to prevent **SQL injection** attacks.
- **Atomic Transactions:** Deposit and withdrawal operations use `con.setAutoCommit(false)` and `con.commit()` to ensure database **ACID compliance**.
- **Masked Card Numbers:** Mini Statement displays only the last 4 digits of the card number (`XXXX XXXX XXXX 1234`).
- **Input Validation:** PIN inputs are validated to be exactly 4 numeric digits before any DB operation.

---

## 🖥 Screenshots / Screens Overview

| Screen             | Class              | Description                                      |
|--------------------|--------------------|--------------------------------------------------|
| Login              | `Login.java`       | Card number + PIN entry with background image    |
| Sign Up (1/3)      | `SignUpOne.java`   | Name, contact, address, gender, marital status   |
| Sign Up (2/3)      | `SignUpTwo.java`   | KYC details — PAN, Aadhar, religion, income      |
| Sign Up (3/3)      | `SignUpThree.java` | Account type selection + card/PIN generation     |
| Dashboard          | `Transactions.java`| Main menu with all transaction options           |
| Deposit            | `Deposit.java`     | Enter custom deposit amount                      |
| Withdraw           | `Withdraw.java`    | Enter custom withdrawal amount                   |
| Fast Cash          | `FastCash.java`    | Quick-select preset withdrawal amounts           |
| Balance Enquiry    | `BalanceEnquiry.java` | PIN-verified balance display                  |
| Mini Statement     | `MiniStatement.java`  | Last 10 transactions + current balance        |
| PIN Change         | `PinChange.java`   | Set a new 4-digit PIN                            |
| Forgot PIN         | `ForgotPin.java`   | Verify identity via registered phone             |
| Reset PIN          | `ResetPin.java`    | Set new PIN after successful verification        |

---

## ⚠️ Known Limitations

- **No session timeout** — The application does not auto-logout after inactivity.
- **Hardcoded DB credentials** in `DBConnection.java` — should be moved to a config file.
- **No login attempt limiting** — Multiple wrong PIN attempts are not blocked.
- **No input validation on signup forms** — Fields like email, phone, and Aadhar are not format-validated.
- **Balance stored as integer (BIGINT)** — Decimal/paisa amounts are not supported.
- **No transfer feature** — Fund transfers between accounts are not implemented.

---

## 🔮 Future Improvements

- [ ] Add fund transfer between accounts
- [ ] Implement account lockout after N failed PIN attempts
- [ ] Move DB config to an external `.properties` file
- [ ] Add input validation for all sign-up fields (email, phone, PAN, Aadhar formats)
- [ ] Support decimal balances (use `DECIMAL(15,2)` instead of `BIGINT`)
- [ ] Add session timeout / auto-logout
- [ ] Implement print receipt functionality
- [ ] Add admin panel for account management
- [ ] Migrate GUI to JavaFX for a modern look and feel

---

## 👤 Author

**Deepanshu Chaurasia**
- GitHub: [@deepanshu-chaurasia29](https://github.com/deepanshu-chaurasia29)
- Email: deepanshustm2003@gmail.com

---

## 📄 License

This project is licensed under the [MIT License](LICENSE).

---

> 💡 **Tip:** This project is ideal for learning Java Swing, JDBC, and MySQL integration. Feel free to fork and extend it!
