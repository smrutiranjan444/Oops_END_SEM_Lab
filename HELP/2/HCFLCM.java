import java.util.Scanner;
class HCFLCM {
    static int hcf(int a, int b) {
        return b == 0 ? a : hcf(b, a % b);
    }
    public static void main(String[] args) {
        System.out.println();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter num1: ");
        int a = sc.nextInt();

        System.out.print("Enter num2: ");
        int b = sc.nextInt();

        int h = hcf(a, b);
        
        System.out.println();
        System.out.println("HCF = " + h);
        System.out.println("LCM = " + (a * b) / h);
        System.out.println();
    }
}