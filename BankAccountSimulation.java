/**
 * Main class to simulate bank account operations
 * Demonstrates real-world banking scenarios
 */
public class BankAccountSimulation {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   BANK ACCOUNT SIMULATION");
        System.out.println("========================================\n");

        // Scenario 1: Basic Account Operations
        System.out.println("--- Scenario 1: Basic Account Operations ---");
        Account account1 = new Account("ACC001", "John Doe", 1000.00);
        account1.displayAccountInfo();

        // Perform transactions
        account1.deposit(500.00);
        account1.withdraw(200.00);
        account1.deposit(150.00);
        account1.withdraw(50.00);

        // Display transaction history
        account1.printTransactionHistory();

        // Scenario 2: Savings Account with Interest
        System.out.println("\n--- Scenario 2: Savings Account with Interest ---");
        SavingsAccount savingsAccount = new SavingsAccount("SAV001", "Jane Smith", 5000.00, 2.5);
        savingsAccount.displayAccountInfo();

        savingsAccount.deposit(1000.00);
        savingsAccount.withdraw(500.00);
        savingsAccount.applyInterest(); // Apply interest
        savingsAccount.deposit(200.00);

        savingsAccount.printTransactionHistory();

        // Scenario 3: Checking Account with Overdraft
        System.out.println("\n--- Scenario 3: Checking Account with Overdraft ---");
        CheckingAccount checkingAccount = new CheckingAccount("CHK001", "Bob Johnson", 500.00, 1000.00);
        checkingAccount.displayAccountInfo();

        checkingAccount.withdraw(300.00);
        checkingAccount.withdraw(400.00);
        checkingAccount.withdraw(500.00); // This should work due to overdraft
        checkingAccount.withdraw(400.00); // This should fail (exceeds overdraft limit)
        checkingAccount.deposit(1000.00); // Deposit to restore balance

        checkingAccount.printTransactionHistory();

        // Scenario 4: Multiple Accounts Simulation
        System.out.println("\n--- Scenario 4: Multiple Accounts Overview ---");
        Account[] accounts = {
            account1,
            savingsAccount,
            checkingAccount
        };

        System.out.println("\n=== Summary of All Accounts ===");
        for (Account acc : accounts) {
            System.out.printf("Account: %s | Holder: %s | Balance: $%.2f%n",
                acc.getAccountNumber(), acc.getAccountHolder(), acc.getBalance());
        }

        System.out.println("\n========================================");
        System.out.println("   SIMULATION COMPLETE");
        System.out.println("========================================");
    }
}

