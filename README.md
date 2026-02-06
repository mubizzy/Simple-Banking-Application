# 🏦 Simple Banking Application

A console-based banking simulation built with Java that allows users to create accounts and perform basic banking operations with proper error handling.

## ✨ Features

- **Account Creation** - Create a new bank account with a custom name and initial deposit
- **Deposit Funds** - Add money to your account with validation
- **Withdraw Funds** - Withdraw money with insufficient funds protection
- **Balance Inquiry** - Check your current account balance at any time
- **Input Validation** - Robust error handling for all user inputs

## 🛠️ Tech Stack

- **Language:** Java 25
- **Build Tool:** Maven
- **Architecture:** Object-Oriented Design

## 📁 Project Structure

```
Simple-Banking-Application/
├── src/
│   └── main/
│       └── java/
│           └── org/example/
│               ├── Main.java                    # Application entry point
│               ├── BankAccount.java             # Core account logic
│               └── InsufficientFundsException.java  # Custom exception
├── pom.xml                                      # Maven configuration
└── README.md
```

## 🚀 Getting Started

### Prerequisites

- Java 25 or higher
- Maven 3.6+

### Running the Application

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd Simple-Banking-Application
   ```

2. **Compile the project**
   ```bash
   mvn compile
   ```

3. **Run the application**
   ```bash
   mvn exec:java -Dexec.mainClass="org.example.Main"
   ```

   Or compile and run directly with Java:
   ```bash
   cd src/main/java
   javac org/example/*.java
   java org.example.Main
   ```

## 📖 Usage

When you run the application, you'll be guided through:

1. **Account Setup** - Enter your name and initial deposit amount
2. **Main Menu** - Choose from the following options:
   - `1` - Deposit money
   - `2` - Withdraw money
   - `3` - Check balance
   - `4` - Exit

### Example Session

```
╔════════════════════════════════════════════╗
║       🏦 SIMPLE BANKING APPLICATION 🏦      ║
╚════════════════════════════════════════════╝

📝 Let's set up your account

Enter your name: John Doe
Enter initial deposit amount ($): 1000

✅ Account created successfully!
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
  Account: 1234567890
  Holder:  John Doe
  Balance: $1000.00
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
```

## 🏗️ Class Overview

### `BankAccount`
Core class representing a bank account with:
- Account number and holder name
- Deposit and withdrawal operations
- Balance checking functionality
- Proper validation and error handling

### `InsufficientFundsException`
Custom checked exception thrown when a withdrawal amount exceeds the available balance.

### `Main`
Application entry point handling:
- User interface and menu display
- Input parsing and validation
- Transaction flow coordination

## 📜 License

This project is open source and available for educational purposes.

---

*Built with ☕ Java*
