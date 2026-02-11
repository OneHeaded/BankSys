# BankSys

**BankSys** is a simple console-based banking application developed to practice and demonstrate core Java concepts. This project simulates basic banking operations, allowing users to manage accounts, perform transactions, and view statements via a command-line interface.

## Project Overview

This project was created as a learning exercise to understand:
- Object-Oriented Programming (OOP) principles.
- Java Collection Framework.
- Separation of Concerns (Service, Repository, Domain layers).
- Exception Handling.
- Console I/O operations.

## Features

The application supports the following operations:
1. **Open Account**: Create a new bank account (Savings/Current) for a customer.
2. **Deposit**: Add funds to an existing account.
3. **Withdraw**: Withdraw funds from an account.
4. **Transfer**: Transfer money between two accounts.
5. **Account Statement**: View the transaction history for a specific account.
6. **List Accounts**: Display all registered accounts.
7. **Search Accounts**: Find accounts by customer name.

## Project Structure

The codebase is organized into the following packages to ensure modularity:

- **`App`**: Contains the `Main` class, which serves as the entry point and handles user interaction.
- **`domain`**: Defines the core data models (`Account`, `Customer`, `Transaction`, etc.).
- **`service`**: Contains business logic interfaces and implementations (`BankService`).
- **`repository`**: Manages data storage and retrieval (in-memory simulation).
- **`exceptions`**: Custom exception handling.
- **`util`**: Utility helper classes.

## How to Run

1. **Compile**: Ensure you have Java installed. Compile the source code from the `src` directory.
2. **Run**: Execute the `App.Main` class.

```bash
javac -d out src/App/Main.java src/domain/*.java src/service/*.java src/service/impl/*.java src/repository/*.java src/util/*.java src/exceptions/*.java
java -cp out App.Main
```

## Future Improvements

- Add file storage (read/write account data).
- Implement loan management system.
- Add interest calculation feature.
- Create multiple account types (Savings, Current).
- Move to database (JDBC/JPA).
- Build REST API with Spring Boot.
- Add authentication & authorization.


## Challenges to Try

- Add account closure functionality.
- Implement transaction limits (daily/monthly).
- Add minimum balance requirement.
- Create account types with different features.
- Add transaction fees calculation.
- Implement overdraft facility.
- Add email notification simulation.
