// Abstract Class Shape
abstract class Shape {

    protected String shapeName;

    // Constructor
    public Shape(String name) {
        this.shapeName = name;
    }

    // Abstract method
    public abstract double area();

    // toString method
    public String toString() {
        return shapeName;
    }
}


// Sphere Class
class Sphere extends Shape {

    private double radius;

    public Sphere(double radius) {
        super("Sphere");
        this.radius = radius;
    }

    @Override
    public double area() {
        return 4 * Math.PI * radius * radius;
    }

    public String toString() {
        return super.toString() + " (radius = " + radius + ")";
    }
}


// Rectangle Class
class Rectangle extends Shape {

    private double length;
    private double width;

    public Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    @Override
    public double area() {
        return length * width;
    }

    public String toString() {
        return super.toString() + " (length = " + length + ", width = " + width + ")";
    }
}


// Cylinder Class
class Cylinder extends Shape {

    private double radius;
    private double height;

    public Cylinder(double radius, double height) {
        super("Cylinder");
        this.radius = radius;
        this.height = height;
    }

    @Override
    public double area() {
        // Given formula in question
        return Math.PI * radius * radius * height;
    }

    public String toString() {
        return super.toString() + " (radius = " + radius + ", height = " + height + ")";
    }
}


// Paint Class
class Paint {

    private double coverage; // sq ft per gallon

    public Paint(double coverage) {
        this.coverage = coverage;
    }

    public double amount(Shape s) {

        double area = s.area();
        double amountNeeded = area / coverage;

        // Print for demonstration
        System.out.println("Painting " + s);
        System.out.println("Area = " + area);
        System.out.println();

        return amountNeeded;
    }
}


// Main Class
public class PaintThings {

    public static void main(String[] args) {
        System.out.println();

        // Paint object (coverage = 350 sq ft per gallon)
        Paint paint = new Paint(350);

        // Shapes
        Shape deck = new Rectangle(20, 35);
        Shape bigBall = new Sphere(15);
        Shape tank = new Cylinder(10, 30);

        // Compute paint required
        double deckAmt = paint.amount(deck);
        double ballAmt = paint.amount(bigBall);
        double tankAmt = paint.amount(tank);

        // Output
        System.out.println("Paint needed for deck: " + deckAmt);
        System.out.println("Paint needed for bigBall: " + ballAmt);
        System.out.println("Paint needed for tank: " + tankAmt);
        System.out.println();
    }
}