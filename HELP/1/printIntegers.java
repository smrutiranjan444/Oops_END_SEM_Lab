import java.util.Scanner;

public class printIntegers{
	public static void main(String args[]){
		System.out.println();
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter how many numbers you want to print: ");
		int num = sc.nextInt();
		
		for(int i = 1; i <= num; i++){
			System.out.println(i);
		}
		System.out.println();
		sc.close();
		
	}
}