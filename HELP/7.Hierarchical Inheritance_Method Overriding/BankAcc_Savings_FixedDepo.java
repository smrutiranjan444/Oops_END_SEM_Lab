import java.util.Scanner;

// Base class
class BankAccount {
    protected String accountNumber;
    protected double balance;
    protected double interestRate;

    Scanner sc = new Scanner(System.in);

    // Method to get user input
    public void getData() {
        System.out.print("Enter Account Number: ");
        accountNumber = sc.nextLine();
        System.out.print("Enter Initial Balance: ");
        balance = sc.nextDouble();
        System.out.print("Enter Interest Rate (%): ");
        interestRate = sc.nextDouble();
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount + ", New Balance: " + balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }
}

// Subclass of BankAccount
class SavingsAccount extends BankAccount {
    private double minimumBalance;

    @Override
    public void getData() {
        super.getData(); // Get base class data
        System.out.print("Enter Minimum Balance: ");
        minimumBalance = sc.nextDouble();
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && (balance - amount) >= minimumBalance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + ", New Balance: " + balance);
        } else {
            System.out.println("Cannot withdraw: Insufficient balance or below minimum balance.");
        }
    }
}

// Subclass of SavingsAccount
class FixedDepositAccount extends SavingsAccount {
    private int term; // in years

    @Override
    public void getData() {
        super.getData(); // Get data from SavingsAccount
        System.out.print("Enter Term (in years): ");
        term = sc.nextInt();
    }

    // Method to calculate interest
    public double getInterest() {
        return balance * interestRate * term / 100;
    }
}

// Main class
public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("");        

        // BankAccount object
        System.out.println("=== Bank Account ===");
        BankAccount bankAcc = new BankAccount();
        bankAcc.getData();
        System.out.print("Enter amount to deposit: ");
        bankAcc.deposit(sc.nextDouble());

        // SavingsAccount object
        System.out.println("\n=== Savings Account ===");
        SavingsAccount savingsAcc = new SavingsAccount();
        savingsAcc.getData();
        System.out.print("Enter amount to deposit: ");
        savingsAcc.deposit(sc.nextDouble());
        System.out.print("Enter amount to withdraw: ");
        savingsAcc.withdraw(sc.nextDouble());

        // FixedDepositAccount object
        System.out.println("\n=== Fixed Deposit Account ===");
        FixedDepositAccount fdAcc = new FixedDepositAccount();
        fdAcc.getData();
        System.out.print("Enter amount to deposit: ");
        fdAcc.deposit(sc.nextDouble());
        System.out.println("Interest earned after term: " + fdAcc.getInterest());
        System.out.println("");
        
        
    }
}
