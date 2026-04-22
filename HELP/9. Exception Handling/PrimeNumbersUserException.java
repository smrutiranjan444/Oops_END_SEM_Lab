// Write a program to print prime numbers between the given range using the user defined exceptions for the cases such as Illegal Argument Exceptions (based on input) and etc.

import java.util.Scanner;

// User-defined exception
class InvalidRangeException extends Exception {
    public InvalidRangeException(String message) {
        super(message);
    }
}

public class PrimeRange {

    // Method to check prime
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    // Method to print primes
    public static void printPrimes(int start, int end) throws InvalidRangeException {

        // Custom validation
        if (start < 0 || end < 0)
            throw new InvalidRangeException("Range cannot contain negative numbers.");

        if (start > end)
            throw new InvalidRangeException("Start value must be less than or equal to end value.");

        System.out.println("Prime numbers between " + start + " and " + end + ":");

        for (int i = start; i <= end; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter start of range: ");
            int start = sc.nextInt();

            System.out.print("Enter end of range: ");
            int end = sc.nextInt();

            // Call method
            printPrimes(start, end);
        } 
        catch (InvalidRangeException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        } 
        catch (IllegalArgumentException e) {
            System.out.println("Illegal Argument: " + e.getMessage());
        } 
        catch (Exception e) {
            System.out.println("Invalid input! Please enter integers only.");
        } 
        finally {
            System.out.println("Program execution completed.");
            sc.close();
        }
    }
}