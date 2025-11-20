/**
 * Checking Account class that extends Account
 * Demonstrates inheritance in Java
 * May include overdraft limit functionality
 */
public class CheckingAccount extends Account {
    private double overdraftLimit;

    public CheckingAccount(String accountNumber, String accountHolder, double initialBalance, double overdraftLimit) {
        super(accountNumber, accountHolder, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    /**
     * Overrides withdraw to allow overdraft up to the limit
     * @param amount The amount to withdraw
     * @return true if withdrawal successful, false otherwise
     */
    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && (balance - amount) >= -overdraftLimit) {
            balance -= amount;
            transactionHistory.add(new Transaction("WITHDRAW", amount, balance));
            if (balance < 0) {
                System.out.println("Warning: Account is overdrawn by $" + String.format("%.2f", Math.abs(balance)));
            }
            return true;
        }
        return false;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    @Override
    public void displayAccountInfo() {
        System.out.println("\n=== Checking Account Information ===");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: $" + String.format("%.2f", balance));
        System.out.println("Overdraft Limit: $" + String.format("%.2f", overdraftLimit));
        System.out.println("Number of Transactions: " + transactionHistory.size());
        System.out.println("====================================\n");
    }
}

