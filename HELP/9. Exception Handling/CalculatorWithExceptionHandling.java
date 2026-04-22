// Write a program to create a basic calculator with all the operations and exceptions which are mentioned during the lecture.
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            double num1 = sc.nextDouble();

            System.out.print("Enter operator (+, -, *, /, %): ");
            char op = sc.next().charAt(0);

            System.out.print("Enter second number: ");
            double num2 = sc.nextDouble();

            double result;

            switch (op) {
                case '+':
                    result = num1 + num2;
                    System.out.println("Result: " + result);
                    break;

                case '-':
                    result = num1 - num2;
                    System.out.println("Result: " + result);
                    break;

                case '*':
                    result = num1 * num2;
                    System.out.println("Result: " + result);
                    break;

                case '/':
                    if (num2 == 0) {
                        throw new ArithmeticException("Cannot divide by zero");
                    }
                    result = num1 / num2;
                    System.out.println("Result: " + result);
                    break;

                case '%':
                    if (num2 == 0) {
                        throw new ArithmeticException("Cannot perform modulus by zero");
                    }
                    result = num1 % num2;
                    System.out.println("Result: " + result);
                    break;

                default:
                    throw new IllegalArgumentException("Invalid operator");
            }
        } 
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Error: " + e.getMessage());
        } 
        catch (IllegalArgumentException e) {
            System.out.println("Invalid Input: " + e.getMessage());
        } 
        catch (Exception e) {
            System.out.println("General Error: Invalid input type");
        } 
        finally {
            System.out.println("Calculator program ended.");
            sc.close();
        }
    }
}