// Write a program to perform matrix operations such as addition, subtraction, multiplication, dot product using the appropriate exceptions.
import java.util.Scanner;

public class MatrixMenuDriven {

    // Read matrix
    static int[][] readMatrix(Scanner sc, int r, int c) {
        int[][] m = new int[r][c];
        System.out.println("Enter elements:");
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                m[i][j] = sc.nextInt();
        return m;
    }

    // Print matrix
    static void printMatrix(int[][] m) {
        for (int[] row : m) {
            for (int val : row)
                System.out.print(val + " ");
            System.out.println();
        }
    }

    // Addition
    static int[][] add(int[][] A, int[][] B) {
        int r = A.length, c = A[0].length;
        int[][] res = new int[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                res[i][j] = A[i][j] + B[i][j];
        return res;
    }

    // Subtraction
    static int[][] subtract(int[][] A, int[][] B) {
        int r = A.length, c = A[0].length;
        int[][] res = new int[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                res[i][j] = A[i][j] - B[i][j];
        return res;
    }

    // Multiplication
    static int[][] multiply(int[][] A, int[][] B) {
        int r1 = A.length, c1 = A[0].length;
        int r2 = B.length, c2 = B[0].length;
        int[][] res = new int[r1][c2];

        for (int i = 0; i < r1; i++)
            for (int j = 0; j < c2; j++)
                for (int k = 0; k < c1; k++)
                    res[i][j] += A[i][k] * B[k][j];

        return res;
    }

    // Dot product (vectors)
    static int dotProduct(int[] A, int[] B) {
        int sum = 0;
        for (int i = 0; i < A.length; i++)
            sum += A[i] * B[i];
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.println("\n===== MATRIX OPERATIONS MENU =====");
                System.out.println("1. Addition");
                System.out.println("2. Subtraction");
                System.out.println("3. Multiplication");
                System.out.println("4. Dot Product");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();

                if (choice == 5) {
                    System.out.println("Exiting program...");
                    break;
                }

                // Input matrices
                System.out.print("Enter rows and columns of Matrix A: ");
                int r1 = sc.nextInt(), c1 = sc.nextInt();
                int[][] A = readMatrix(sc, r1, c1);

                System.out.print("Enter rows and columns of Matrix B: ");
                int r2 = sc.nextInt(), c2 = sc.nextInt();
                int[][] B = readMatrix(sc, r2, c2);

                switch (choice) {
                    case 1: // Addition
                        if (r1 != r2 || c1 != c2)
                            throw new IllegalArgumentException("Addition requires same dimensions.");
                        printMatrix(add(A, B));
                        break;

                    case 2: // Subtraction
                        if (r1 != r2 || c1 != c2)
                            throw new IllegalArgumentException("Subtraction requires same dimensions.");
                        printMatrix(subtract(A, B));
                        break;

                    case 3: // Multiplication
                        if (c1 != r2)
                            throw new IllegalArgumentException("Invalid dimensions for multiplication.");
                        printMatrix(multiply(A, B));
                        break;

                    case 4: // Dot Product
                        if (!(r1 == 1 && r2 == 1 && c1 == c2))
                            throw new IllegalArgumentException("Dot product requires row vectors of same size.");
                        int result = dotProduct(A[0], B[0]);
                        System.out.println("Dot Product: " + result);
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            } 
            catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } 
            catch (Exception e) {
                System.out.println("Invalid input! Please enter integers only.");
                sc.nextLine(); // clear buffer
            }
        }

        sc.close();
        System.out.println("Program finished.");
    }
}