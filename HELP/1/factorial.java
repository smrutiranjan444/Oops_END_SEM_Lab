import java.util.Scanner;
public class factorial{
	
	public static void factorial(int num){
		int fact = 1;
		for(int i = 1; i <= num; i++){
			fact *= i;
		}
		System.out.println("Factorial of a " + num + ": " + fact);
	}
	
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println();
		System.out.print("Enter a number: ");
		int num = sc.nextInt();
		factorial(num);
		System.out.println();
		sc.close();
	}
}
