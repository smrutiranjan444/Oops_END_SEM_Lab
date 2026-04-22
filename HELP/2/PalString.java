import java.util.Scanner;

class PalString {
    public static void main(String[] args) {
        System.out.println();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        String reverse = "";

        // Reverse the string
        for (int i = str.length() - 1; i >= 0; i--) {
            reverse = reverse + str.charAt(i);
        }

        System.out.println("Reversed string: " + reverse);

        // Palindrome check
        if (str.equals(reverse)) {
            System.out.println("The given string is a PALINDROME.");
        } else {
            System.out.println("The given string is NOT a Palindrome.");
        }
        System.out.println();
        sc.close();
    }
}
