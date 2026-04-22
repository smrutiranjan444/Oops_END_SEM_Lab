import java.util.Scanner;

class Box {

    private double length;
    private double breadth;
    private double height;

    // Parameterized constructor
    Box(double l, double b, double h) {
        length = l;
        breadth = b;
        height = h;
    }

    // Constructor with object argument (copy constructor)
    Box(Box obj) {
        length = obj.length;
        breadth = obj.breadth;
        height = obj.height;
    }

    // Method to calculate volume
    double volume() {
        return length * breadth * height;
    }
}

// Main Class
public class Q3 {
    public static void main(String[] args) {
        System.out.println();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Length: ");
        double l = sc.nextDouble();

        System.out.print("Enter Breadth: ");
        double b = sc.nextDouble();

        System.out.print("Enter Height: ");
        double h = sc.nextDouble();

        // Create first object using user input
        Box box1 = new Box(l, b, h);

        // Create second object using object argument constructor
        Box box2 = new Box(box1);

        // Print volume
        System.out.println();
        System.out.println("📦 Volume of the Box: " + box2.volume());
        System.out.println();

        sc.close();
    }
}
