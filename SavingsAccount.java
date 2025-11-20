/**
 * Savings Account class that extends Account
 * Demonstrates inheritance in Java
 * May include interest rate functionality
 */
public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String accountNumber, String accountHolder, double initialBalance, double interestRate) {
        super(accountNumber, accountHolder, initialBalance);
        this.interestRate = interestRate;
    }

    /**
     * Applies interest to the savings account
     */
    public void applyInterest() {
        double interest = balance * (interestRate / 100);
        deposit(interest);
        System.out.println("Interest of $" + String.format("%.2f", interest) + " applied to savings account.");
    }

    public double getInterestRate() {
        return interestRate;
    }

    @Override
    public void displayAccountInfo() {
        System.out.println("\n=== Savings Account Information ===");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: $" + String.format("%.2f", balance));
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Number of Transactions: " + transactionHistory.size());
        System.out.println("===================================\n");
    }
}

