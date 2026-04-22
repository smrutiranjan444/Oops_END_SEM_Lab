import java.util.Scanner;
public class fibonacci{
	
	public static void fibonacci(int terms){
		int a = 0 , b = 1;
		for(int i = 1; i <= terms; i++){
			int next = a+b;
			System.out.print(a + " ");
			a = b;
			b = next;
		}
	}
	
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println();
		
		System.out.print("Enter number of terms: ");
		int terms = sc.nextInt();
		
		fibonacci(terms);
		System.out.println();	
	}
}