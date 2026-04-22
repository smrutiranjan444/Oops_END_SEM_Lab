import java.util.Scanner;

class Student {

    int rollNo;
    String name;
    double marks;

    // Parameterized constructor
    Student(int r, String n, double m) {
        rollNo = r;
        name = n;
        marks = m;
    }

    // Method to check whether two objects are equal
    static boolean isEqual(Student s1, Student s2) {

        if (s1.rollNo == s2.rollNo &&
            s1.name.equals(s2.name) &&
            s1.marks == s2.marks) {
            return true;
        }
        return false;
    }
}

// Main Class
public class Q5 {
    public static void main(String[] args) {
        System.out.println();
        Scanner sc = new Scanner(System.in);

        // Input for first student
        System.out.println("Enter details of Student 1");
        System.out.print("Roll No: ");
        int r1 = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Name: ");
        String n1 = sc.nextLine();

        System.out.print("Marks: ");
        double m1 = sc.nextDouble();

        // Input for second student
        System.out.println("\nEnter details of Student 2");
        System.out.print("Roll No: ");
        int r2 = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Name: ");
        String n2 = sc.nextLine();

        System.out.print("Marks: ");
        double m2 = sc.nextDouble();

        // Create objects
        Student s1 = new Student(r1, n1, m1);
        Student s2 = new Student(r2, n2, m2);

        // Check equality
        if (Student.isEqual(s1, s2)) {
            System.out.println("\n✅ Both Student objects are EQUAL");
        } else {
            System.out.println("\n❌ Student objects are NOT EQUAL");
        }

        System.out.println();
        sc.close();
    }
}
