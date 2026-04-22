import java.util.Scanner;

// Parent Class
class BankAccount {
    protected double balance; // balance of the account

    // Method to get user input for initial balance
    void getData() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter initial balance: ");
        balance = sc.nextDouble();
    }

    // Method to deposit money into balance
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    // Method to display current balance
    public void displayBalance() {
        System.out.println("\nCurrent balance: " + balance);
        System.out.println("");
       
    }
}

// Subclass for savings account
class SavingAccount extends BankAccount {
    private double interestRate = 0.05; // 5% interest rate

    @Override
    public void deposit(double amount) {
        // Add deposit amount
        balance += amount;

        // Add interest
        double interest = balance * interestRate;
        balance += interest;
        System.out.println("\nDeposited: " + amount + " with interest: " + interest);
        
    }
}

// Subclass for checking account
class CheckingAccount extends BankAccount {

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("\nDeposited: " + amount + ". Thank you for using Checking Account!");
    }
}

// Main class
public class Q4 {
    public static void main(String[] args) {
    		System.out.println("");

        Scanner sc = new Scanner(System.in);

        // Ask user which account type
        System.out.print("Enter account type (1 for Savings, 2 for Checking): ");
        int choice = sc.nextInt();

        BankAccount account;

        if (choice == 1) {
            account = new SavingAccount();
        } else {
            account = new CheckingAccount();
        }

        // Get initial balance
        account.getData();

        // Deposit money
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();
        account.deposit(amount);

        // Show updated balance
        account.displayBalance();
        
    }
}

