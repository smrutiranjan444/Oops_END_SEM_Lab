import java.util.Scanner;

class NullMatrix {
    public static void main(String[] args) {
        System.out.println();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int r = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int c = sc.nextInt();

        boolean isNull = true;

        System.out.println("Enter matrix elements:");

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print("Element [" + i + "][" + j + "]: ");
                int x = sc.nextInt();
                if (x != 0) {
                    isNull = false;
                }
            }
        }

        System.out.println();
        if (isNull) {
            System.out.println("The given matrix is a NULL MATRIX.");
        } else {
            System.out.println("The given matrix is NOT a Null Matrix.");
        }
        System.out.println();
    }
}
