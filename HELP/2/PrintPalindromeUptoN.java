import java.util.Scanner;
class PalindromeNum {
    public static void main(String[] args) {
        System.out.println();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        System.out.println("Palindrome Number from 1 to " + n);
        for(int i = 1; i <= n; i++) {
            int temp = i, rev = 0;
            while(temp > 0) {
                rev = rev * 10 + temp % 10;
                temp /= 10;
            }
            if(rev == i)
                System.out.print(i + " ");
        }
        System.out.println();
        System.out.println();c
        sc.close();
    }
}