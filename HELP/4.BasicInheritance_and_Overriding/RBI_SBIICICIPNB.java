import java.util.Scanner;

// RBI Base Class
class RBI {
    protected double minInterestRate = 4.0;
    protected double minBalance = 1000;
    protected double maxWithdrawalLimit = 50000;

    public double getInterestRate() {
        return minInterestRate;
    }

    public double getMinBalance() {
        return minBalance;
    }

    public double getMaxWithdrawalLimit() {
        return maxWithdrawalLimit;
    }
}

// SBI Derived Class
class SBI extends RBI {
    @Override
    public double getInterestRate() {
        return 4.5;
    }
}

// ICICI Derived Class
class ICICI extends RBI {
    @Override
    public double getInterestRate() {
        return 5.0;
    }
}

// PNB Derived Class
class PNB extends RBI {
    @Override
    public double getInterestRate() {
        return 4.25;
    }
}

// Customer Class
class Customer {
    private int customerId;
    private String name;

    public Customer(int customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }
}

// Account Class
class Account {
    private Customer customer;
    private RBI bank;
    private double balance;

    public Account(Customer customer, RBI bank, double balance) {
        this.customer = customer;
        this.bank = bank;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited Amount: ₹" + amount);
    }

    public void withdraw(double amount) {
        if (amount > bank.getMaxWithdrawalLimit()) {
            System.out.println("Withdrawal Failed: Exceeds RBI withdrawal limit!");
        } else if (balance - amount < bank.getMinBalance()) {
            System.out.println("Withdrawal Failed: Minimum balance must be maintained!");
        } else {
            balance -= amount;
            System.out.println("Withdrawn Amount: ₹" + amount);
        }
    }

    public void displayDetails() {
        System.out.println("\n----- Account Details -----");
        System.out.println("Customer Name : " + customer.getName());
        System.out.println("Customer ID   : " + customer.getCustomerId());
        System.out.println("Bank Name     : " + bank.getClass().getSimpleName());
        System.out.println("Balance       : ₹" + balance);
        System.out.println("Interest Rate : " + bank.getInterestRate() + "%");
    }
}

// Main Class
public class Q1 {
    public static void main(String[] args) {
        System.out.println();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Customer ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.println("\nChoose Bank:");
        System.out.println("1. SBI");
        System.out.println("2. ICICI");
        System.out.println("3. PNB");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        RBI bank;
        switch (choice) {
            case 1:
                bank = new SBI();
                break;
            case 2:
                bank = new ICICI();
                break;
            case 3:
                bank = new PNB();
                break;
            default:
                System.out.println("Invalid choice! Defaulting to SBI.");
                bank = new SBI();
        }

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        Customer customer = new Customer(id, name);
        Account account = new Account(customer, bank, balance);

        account.displayDetails();

        System.out.print("\nEnter deposit amount: ");
        double depositAmt = sc.nextDouble();
        account.deposit(depositAmt);

        System.out.print("Enter withdrawal amount: ");
        double withdrawAmt = sc.nextDouble();
        account.withdraw(withdrawAmt);

        account.displayDetails();
        System.out.println();

        sc.close();
    }
}
