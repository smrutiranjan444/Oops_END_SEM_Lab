import java.util.Scanner;

class Search{

    // Linear Search Method
    static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key)
                return i;
        }
        return -1;
    }

    // Binary Search Method (array must be sorted)
    static int binarySearch(int[] arr, int key) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == key)
                return mid;
            else if (arr[mid] < key)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements (in sorted order for Binary Search):");
        for (int i = 0; i < n; i++) {
            System.out.print("Element " + i + ": ");
            arr[i] = sc.nextInt();
        }
        System.out.println();
        System.out.print("Enter element to search: ");
        int key = sc.nextInt();
        System.out.println();

        // Linear Search
        int linResult = linearSearch(arr, key);
        if (linResult != -1)
            System.out.println("Linear Search: Element found at position " + linResult);
        else
            System.out.println("Linear Search: Element not found");

        // Binary Search
        int binResult = binarySearch(arr, key);
        if (binResult != -1)
            System.out.println("Binary Search: Element found at position " + binResult);
        else
            System.out.println("Binary Search: Element not found");

        System.out.println();
        sc.close();
    }
}
