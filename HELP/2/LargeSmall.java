import java.util.Scanner;
class LargeSmall {
    public static void main(String[] args) {
        System.out.println();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
        int maxPos = 0, minPos = 0;

        for(int i = 1; i <= n; i++) {
            int x = sc.nextInt();
            if(x > max) { max = x; maxPos = i; }
            if(x < min) { min = x; minPos = i; }
        }

        System.out.println("Max = " + max + " at " + maxPos);
        System.out.println("Min = " + min + " at " + minPos);
        System.out.println();
        sc.close();
    }
}