# Bank Account Simulation

A Java OOP-based bank account simulation system that demonstrates basic banking operations, transaction history tracking, and inheritance concepts.

## Tools Used

- **Java**: Programming language for implementing the bank account simulation
- **VS Code**: Integrated Development Environment (IDE) for writing and editing code
- **Terminal**: Command-line interface for compiling and running Java programs

## Features

- **Account Management**: Basic account operations (deposit, withdraw, balance tracking)
- **Transaction History**: Complete record of all transactions with timestamps
- **Account Types**: 
  - Basic Account
  - Savings Account (with interest rate)
  - Checking Account (with overdraft limit)
- **Inheritance**: Demonstrates OOP inheritance principles

## Classes

1. **Transaction.java**: Represents a single bank transaction
2. **Account.java**: Base account class with core banking functionality
3. **SavingsAccount.java**: Extends Account with interest rate functionality
4. **CheckingAccount.java**: Extends Account with overdraft limit capability
5. **BankAccountSimulation.java**: Main class with simulation scenarios

## How to Run

### Compile all Java files:
```bash
javac *.java
```

### Run the simulation:
```bash
java BankAccountSimulation
```

## Example Output

The simulation demonstrates:
- Basic deposit and withdrawal operations
- Transaction history tracking
- Interest calculation for savings accounts
- Overdraft functionality for checking accounts
- Multiple account management

## Learning Objectives

- Object-Oriented Programming (OOP) concepts
- Class inheritance
- Encapsulation
- Transaction management
- Real-world banking scenario simulation

