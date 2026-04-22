
// (a) Single try and catch block
public class SingleTryCatch {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;
            int result = a / b;   // ArithmeticException
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Exception caught: Division by zero is not allowed");
        }
    }
}

// (b) Multiple catch blocks
public class MultipleCatchExample {
    public static void main(String[] args) {
        try {
            int arr[] = new int[5];
            arr[10] = 50;   // ArrayIndexOutOfBoundsException

            int a = 10 / 0; // ArithmeticException (won’t execute)
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index is out of bounds");
        } 
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
        catch (Exception e) {
            System.out.println("General Exception occurred");
        }
    }
}

// (c) Try, catch and finally blocks.
public class FinallyExample {
    public static void main(String[] args) {
        try {
            int a = 20;
            int b = 0;
            int result = a / b;  // Exception
            System.out.println("Result: " + result);
        } 
        catch (ArithmeticException e) {
            System.out.println("Exception handled: Division by zero");
        } 
        finally {
            System.out.println("Finally block always executes");
        }
    }
}