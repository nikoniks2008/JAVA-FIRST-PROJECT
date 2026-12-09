import java.util.InputMismatchException;
import java.util.Scanner;

// Step 1: Custom Exception Class
// Extends Exception to create a checked exception for insufficient funds
class InsufficientFundsException extends Exception {

    // Constructor accepting a custom error message
    public InsufficientFundsException(String message) {
        super(message); // Passes the custom message up to the parent Exception class
    }
}

// Steps 2 & 3: Base Class Architecture (Encapsulation) & Core Business Logic
class BankAccount {
    // Restricts direct access to these fields from outside the class (Encapsulation)[span_1](start_span)[span_1](end_span)
    private String accountNumber;
    private String accountHolder;
    private double balance;

    // Constructor to initialize account attributes[span_2](start_span)[span_2](end_span)
    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Public getter methods to safely view private fields from outside the class[span_3](start_span)[span_3](end_span)
    public String getAccountNumber() {
        // Returns the private account number
        return accountNumber;
    }

    public String getAccountHolder() {
        // Returns the private account holder name
        return accountHolder;
    }

    public double getBalance() {
        // Returns the private balance
        return balance;
    }

    // Core business logic for deposits
    public void deposit(double amount) {
        // 'throw' explicitly triggers an IllegalArgumentException when amount is <= 0[span_4](start_span)[span_4](end_span)
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid Amount! Deposit must be greater than 0.");
        }
        balance += amount; // Updates balance when deposit is valid
    }

    // Core business logic for withdrawals
    // 'throws InsufficientFundsException' declares that this method can throw a checked exception[span_5](start_span)[span_5](end_span)
    public void withdraw(double amount) throws InsufficientFundsException {
        // Throws an unchecked exception if withdrawal amount is zero or negative[span_6](start_span)[span_6](end_span)
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid Amount! Withdrawal must be greater than 0.");
        }
        // Throws custom checked exception if withdrawal exceeds current balance[span_7](start_span)[span_7](end_span)
        if (amount > balance) {
            throw new InsufficientFundsException(
                    "Insufficient Funds! Required: $" + String.format("%.2f", amount)
                            + ", Available: $" + String.format("%.2f", balance));
        }
        balance -= amount; // Deducts amount from balance when withdrawal succeeds
    }
}

// Step 4: Interactive Main Application & Exception Handling[span_8](start_span)[span_8](end_span)
public class Main {
    public static void main(String[] args) {
        // Scanner reads user input from the console[span_9](start_span)[span_9](end_span)
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== BANK ACCOUNT EXCEPTION GATEKEEPER ===");

        // Create and display initial BankAccount instance[span_10](start_span)[span_10](end_span)
        BankAccount account = new BankAccount("ACC-1001", "Alex Cruz", 500.00);
        System.out.printf("Account Created: %s (Holder: %s, Balance: $%.2f)%n",
                account.getAccountNumber(),
                account.getAccountHolder(),
                account.getBalance());

        // Wrap input processing and account operations inside try-catch-finally[span_11](start_span)[span_11](end_span)
        try {
            // Prompt for and process withdrawal
            System.out.print("Enter withdrawal amount: ");
            double withdrawAmount = scanner.nextDouble();
            account.withdraw(withdrawAmount);
            System.out.printf("Withdrawal successful! Current Balance: $%.2f%n", account.getBalance());

            // Prompt for and process deposit
            System.out.print("Enter deposit amount: ");
            double depositAmount = scanner.nextDouble();
            account.deposit(depositAmount);
            System.out.printf("Deposit successful! Current Balance: $%.2f%n", account.getBalance());

        } catch (InputMismatchException e) {
            // Handles non-numeric input from Scanner[span_12](start_span)[span_12](end_span)
            System.out.println("[EXCEPTION CAUGHT]: Invalid input! Please enter a valid numeric amount.");
        } catch (InsufficientFundsException e) {
            // Handles withdrawal amounts greater than available balance[span_13](start_span)[span_13](end_span)
            System.out.println("[EXCEPTION CAUGHT]: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            // Hand