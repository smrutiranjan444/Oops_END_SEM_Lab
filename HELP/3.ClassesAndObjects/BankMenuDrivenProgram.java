import java.util.Scanner;

class BankAccount {
    int accNo;
    String name;
    double balance;

    // Constructor
    BankAccount(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    void display() {
        System.out.println(accNo + "\t" + name + "\t" + balance);
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Amount deposited successfully.");
    }

    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("Amount withdrawn successfully.");
        }
    }
}

public class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println();

        // Sample accounts
        BankAccount[] acc = new BankAccount[3];
        acc[0] = new BankAccount(101, "Amit", 5000);
        acc[1] = new BankAccount(102, "Piyush", 8000);
        acc[2] = new BankAccount(103, "Ravi", 12000);

        int choice;
        System.out.println("\n===== BANK MENU =====");
        System.out.println("1. Display all account details");
        System.out.println("2. Search by account number");
        System.out.println("3. Deposit the amount");
        System.out.println("4. Withdraw the amount");
        System.out.println("5. Exit");
        System.out.println();
        do {
            System.out.println();
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\nAccNo\tName\tBalance");
                    for (BankAccount a : acc) {
                        a.display();
                    }
                    break;

                case 2:
                    System.out.println();
                    System.out.print("Enter account number: ");
                    int searchAcc = sc.nextInt();
                    System.out.println();
                    boolean found = false;
                    for (BankAccount a : acc) {
                        if (a.accNo == searchAcc) {
                            System.out.println("Account Found:");
                            System.out.println("AccNo\tName\tBalance");
                            a.display();
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Account not found!");
                    }
                    break;

                case 3:
                    System.out.println();
                    System.out.print("Enter account number: ");
                    int depAcc = sc.nextInt();
                    System.out.print("Enter deposit amount: ");
                    double depAmt = sc.nextDouble();

                    for (BankAccount a : acc) {
                        if (a.accNo == depAcc) {
                            a.deposit(depAmt);
                            System.out.println("Updated Balance: " + a.balance);
                            break;
                        }
                    }
                    break;

                case 4:
                    System.out.println();
                    System.out.print("Enter account number: ");
                    int withAcc = sc.nextInt();
                    System.out.print("Enter withdraw amount: ");
                    double withAmt = sc.nextDouble();

                    for (BankAccount a : acc) {
                        if (a.accNo == withAcc) {
                            a.withdraw(withAmt);
                            System.out.println("Updated Balance: " + a.balance);
                            break;
                        }
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using Bank System!");
                    System.out.println();
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}
