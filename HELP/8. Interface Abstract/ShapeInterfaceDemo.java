import java.util.*;

// Shape Interface
interface Shape {

    double getArea();

    double getPerimeter();
}

// Circle Class
class Circle implements Shape {

    private double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}

// Rectangle Class
class Rectangle implements Shape {

    private double length;
    private double breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public double getArea() {
        return length * breadth;
    }

    public double getPerimeter() {
        return 2 * (length + breadth);
    }
}

// Triangle Class
class Triangle implements Shape {

    private double a, b, c;

    Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getArea() {
        double s = (a + b + c) / 2;   // semi-perimeter
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    public double getPerimeter() {
        return a + b + c;
    }
}


// Test Class
public class Q4 {

    public static void main(String[] args) {

        System.out.println();

        Scanner sc = new Scanner(System.in);

        // Circle Input
        System.out.print("Enter radius of circle: ");
        double r = sc.nextDouble();
        Shape circle = new Circle(r);

        // Rectangle Input
        System.out.print("Enter length and breadth of rectangle: ");
        double l = sc.nextDouble();
        double b = sc.nextDouble();
        Shape rectangle = new Rectangle(l, b);

        // Triangle Input
        System.out.print("Enter three sides of triangle: ");
        double a = sc.nextDouble();
        double c = sc.nextDouble();
        double d = sc.nextDouble();
        Shape triangle = new Triangle(a, c, d);

        // Output
        System.out.println("\n--- Results ---");

        System.out.println("Circle -> Area: " + circle.getArea() +
                           ", Perimeter: " + circle.getPerimeter());

        System.out.println("Rectangle -> Area: " + rectangle.getArea() +
                           ", Perimeter: " + rectangle.getPerimeter());

        System.out.println("Triangle -> Area: " + triangle.getArea() +
                           ", Perimeter: " + triangle.getPerimeter());

        sc.close();
        System.out.println();
    }
}