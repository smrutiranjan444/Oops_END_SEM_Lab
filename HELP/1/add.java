import java.util.Scanner;
public class add{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println();
		
		System.out.print("Enter first number: ");
		int num1 = sc.nextInt();
		
		System.out.print("Enter second number: ");
		int num2 = sc.nextInt();
		
		int sum = num1 + num2;
		System.out.println(num1 + " + " + num2 + " = " + sum);
		System.out.println();
		sc.close();
	}
} 