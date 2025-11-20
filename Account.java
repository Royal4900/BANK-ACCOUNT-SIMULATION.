import java.util.ArrayList;
import java.util.List;

/**
 * Base Account class representing a bank account
 * Implements basic bank operations: deposit, withdraw, balance tracking, and transaction history
 */
public class Account {
    protected String accountNumber;
    protected String accountHolder;
    protected double balance;
    protected List<Transaction> transactionHistory;

    public Account(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        
        // Record initial deposit if balance > 0
        if (initialBalance > 0) {
            transactionHistory.add(new Transaction("DEPOSIT", initialBalance, balance));
        }
    }

    /**
     * Deposits money into the account
     * @param amount The amount to deposit
     * @return true if deposit successful, false otherwise
     */
    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add(new Transaction("DEPOSIT", amount, balance));
            return true;
        }
        return false;
    }

    /**
     * Withdraws money from the account
     * @param amount The amount to withdraw
     * @return true if withdrawal successful, false otherwise
     */
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add(new Transaction("WITHDRAW", amount, balance));
            return true;
        }
        return false;
    }

    /**
     * Gets the current account balance
     * @return Current balance
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Gets the account number
     * @return Account number
     */
    public String getAccountNumber() {
        return accountNumber;
    }

    /**
     * Gets the account holder name
     * @return Account holder name
     */
    public String getAccountHolder() {
        return accountHolder;
    }

    /**
     * Gets the transaction history
     * @return List of transactions
     */
    public List<Transaction> getTransactionHistory() {
        return new ArrayList<>(transactionHistory);
    }

    /**
     * Prints the transaction history
     */
    public void printTransactionHistory() {
        System.out.println("\n=== Transaction History for Account: " + accountNumber + " ===");
        System.out.println("Account Holder: " + accountHolder);
        
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            for (Transaction transaction : transactionHistory) {
                System.out.println(transaction);
            }
        }
        System.out.println("Current Balance: $" + String.format("%.2f", balance));
        System.out.println("===============================================\n");
    }

    /**
     * Displays account summary
     */
    public void displayAccountInfo() {
        System.out.println("\n=== Account Information ===");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: $" + String.format("%.2f", balance));
        System.out.println("Number of Transactions: " + transactionHistory.size());
        System.out.println("==========================\n");
    }
}

