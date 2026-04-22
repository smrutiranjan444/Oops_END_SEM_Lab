import java.util.Scanner;

class Diff {
    public static void main(String[] args) {
        System.out.println();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element " + i + ": ");
            arr[i] = sc.nextInt();
        }

        int max = arr[0];
        int min = arr[0];

        // Find max and min
        for (int i = 1; i < n; i++) {
            if (arr[i] > max)
                max = arr[i];
            if (arr[i] < min)
                min = arr[i];
        }

        int difference = max - min;

        System.out.println();
        System.out.println("Maximum number = " + max);
        System.out.println("Minimum number = " + min);
        System.out.println("Difference (" + max + " - " + min + ") = "+ difference);
        System.out.println();
    }
}
