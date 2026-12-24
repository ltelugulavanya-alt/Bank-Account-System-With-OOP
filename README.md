# Bank Account System with OOP

A Java console application demonstrating Object-Oriented Programming concepts.

## OOP Concepts Used
- **Abstraction**: Abstract `Account` class
- **Inheritance**: `SavingsAccount` and `CurrentAccount` extend `Account`
- **Polymorphism**: `withdraw()` method overridden in subclasses
- **Encapsulation**: Private fields with getters/setters
- **Exception Handling**: Custom `InsufficientFundsException`

## Features
- Create Savings / Current accounts
- Deposit and Withdraw money
- Minimum balance for Savings account
- Overdraft facility for Current account
- Transaction history

## How to Run
```bash
javac *.java
java Main
