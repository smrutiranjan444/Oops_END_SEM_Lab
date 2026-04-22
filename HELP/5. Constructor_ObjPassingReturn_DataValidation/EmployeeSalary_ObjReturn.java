import java.util.Scanner;

class Employee {

    int empId;
    String name;
    double salary;
    double pf;
    double allowance;

    // Default constructor
    Employee() {
        empId = 0;
        name = "NA";
        salary = 0;
    }

    // Constructor with object as parameter (Copy Constructor)
    Employee(Employee e) {
        empId = e.empId;
        name = e.name;
        salary = e.salary;
        pf = e.pf;
        allowance = e.allowance;
    }

    // Constructor with parameters
    Employee(int id, String n, double sal) {
        empId = id;
        name = n;
        salary = sal;
    }

    // Calculate PF and Allowance and return object
    Employee calculate() {
        Employee temp = new Employee(this);

        temp.pf = salary * 0.12;          // 12% PF
        temp.allowance = salary * 0.20;  // 20% Allowance

        return temp;
    }

    // Display employee details
    void display() {
        System.out.println("Employee ID   : " + empId);
        System.out.println("Employee Name : " + name);
        System.out.println("Salary        : " + salary);
        System.out.println("PF            : " + pf);
        System.out.println("Allowance     : " + allowance);
    }
}

// Main Class
public class Q4 {
    public static void main(String[] args) {
        System.out.println();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Salary: ");
        double sal = sc.nextDouble();

        Employee emp = new Employee(id, name, sal);

        // Call calculate method
        Employee result = emp.calculate();

        System.out.println("\n📄 Employee Salary Details");
        result.display();

        System.out.println();
        sc.close();
    }
}