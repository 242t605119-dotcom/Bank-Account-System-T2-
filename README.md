# Bank Account Management System

A Java-based Bank Account Management System developed using Object-Oriented Programming (OOP) concepts. This project simulates basic banking operations with transaction tracking, exception handling, and automated testing.

## Features

- Open Savings and Current Accounts
- Deposit and withdraw money
- Transfer money between accounts
- Maintain minimum balance in Savings Accounts
- Support overdraft limits in Current Accounts
- View transaction history with date, type, amount, and balance
- Print account statements
- View all registered accounts
- Handle invalid transactions using custom exceptions

## OOP Concepts Used

- **Encapsulation:** Protecting account details using private fields.
- **Inheritance:** SavingsAccount and CurrentAccount extend Account.
- **Abstraction:** Account is an abstract class.
- **Polymorphism:** Different withdrawal rules for different account types.

## Technologies Used

- Java 25
- Maven
- JUnit 5
- VS Code

## Project Structure

```text
BankAccountSystem/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── Account.java
│   │       ├── Bank.java
│   │       ├── BankApp.java
│   │       ├── SavingsAccount.java
│   │       ├── CurrentAccount.java
│   │       ├── Transaction.java
│   │       └── InsufficientFundsException.java
│   │
│   └── test/
│       └── java/
│           └── BankTest.java
│
├── pom.xml
└── README.md
```

## How to Run

1. Clone this repository:

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

2. Open the project folder in the terminal.

3. Run the tests:

```bash
mvn test
```

4. Run the application:

```bash
mvn exec:java
```

## Testing

JUnit 5 is used to test important banking operations, including:

- Deposits
- Withdrawals
- Minimum balance validation
- Successful transfers
- Failed transfers

## Learning Outcomes

This project helped me understand how Java OOP concepts can be applied to a real-world banking scenario, along with exception handling, transaction management, Maven, and unit testing.

## Author

**T. Nandhini**
