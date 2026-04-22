// Write a program to create a class for banking application and perform the tasks of withdrawal, deposit, check balance, change PIN as member functions and constructors for initialization and use appropriate exceptions.
import java.util.Scanner;

// Custom Exception for insufficient balance
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

// Custom Exception for invalid PIN
class InvalidPINException extends Exception {
    public InvalidPINException(String message) {
        super(message);
    }
}

class BankAccount {
    private String accountHolder;
    private double balance;
    private int pin;

    // Constructor
    public BankAccount(String name, double balance, int pin) {
        this.accountHolder = name;
        this.balance = balance;
        this.pin = pin;
    }

    // Deposit
    public void deposit(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Deposit amount must be positive.");
        
        balance += amount;
        System.out.println("Amount deposited successfully.");
    }

    // Withdraw
    public void withdraw(double amount, int enteredPin) 
            throws InsufficientBalanceException, InvalidPINException {

        if (enteredPin != pin)
            throw new InvalidPINException("Incorrect PIN.");

        if (amount > balance)
            throw new InsufficientBalanceException("Insufficient balance.");

        if (amount <= 0)
            throw new IllegalArgumentException("Invalid withdrawal amount.");

        balance -= amount;
        System.out.println("Withdrawal successful.");
    }

    // Check balance
    public void checkBalance(int enteredPin) throws InvalidPINException {
        if (enteredPin != pin)
            throw new InvalidPINException("Incorrect PIN.");

        System.out.println("Current Balance: " + balance);
    }

    // Change PIN
    public void changePIN(int oldPin, int newPin) throws InvalidPINException {
        if (oldPin != pin)
            throw new InvalidPINException("Incorrect old PIN.");

        pin = newPin;
        System.out.println("PIN changed successfully.");
    }
}

public class BankingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create account
        BankAccount acc = new BankAccount("Piyush", 1000.0, 1234);

        while (true) {
            try {
                System.out.println("\n==== BANK MENU ====");
                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Check Balance");
                System.out.println("4. Change PIN");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();

                if (choice == 5) {
                    System.out.println("Thank you for using banking system.");
                    break;
                }

                switch (choice) {
                    case 1:
                        System.out.print("Enter amount to deposit: ");
                        double dep = sc.nextDouble();
                        acc.deposit(dep);
                        break;

                    case 2:
                        System.out.print("Enter amount to withdraw: ");
                        double wd = sc.nextDouble();
                        System.out.print("Enter PIN: ");
                        int pin1 = sc.nextInt();
                        acc.withdraw(wd, pin1);
                        break;

                    case 3:
                        System.out.print("Enter PIN: ");
                        int pin2 = sc.nextInt();
                        acc.checkBalance(pin2);
                        break;

                    case 4:
                        System.out.print("Enter old PIN: ");
                        int oldPin = sc.nextInt();
                        System.out.print("Enter new PIN: ");
                        int newPin = sc.nextInt();
                        acc.changePIN(oldPin, newPin);
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            } 
            catch (InvalidPINException e) {
                System.out.println("PIN Error: " + e.getMessage());
            } 
            catch (InsufficientBalanceException e) {
                System.out.println("Balance Error: " + e.getMessage());
            } 
            catch (IllegalArgumentException e) {
                System.out.println("Invalid Input: " + e.getMessage());
            } 
            catch (Exception e) {
                System.out.println("Invalid input! Please enter correct values.");
                sc.nextLine(); // clear buffer
            }
        }

        sc.close();
        System.out.println("Program ended.");
    }
}