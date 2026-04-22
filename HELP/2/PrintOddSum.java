import java.util.Scanner;
public class OddSum{
	public static void main(String args[]){
		System.out.println();
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a range of odd number (1 to n): ");
		int num = sc.nextInt();
		System.out.println();
		int sum = 0;
		for(int i= 1; i <= num; i++ ){
			if(i % 2 != 0){
				sum += i;
				System.out.print(i + " ");
			}
		}
		System.out.println();
		System.out.println("Sum of Odd numbers: " + sum);
		System.out.println();
	}
}