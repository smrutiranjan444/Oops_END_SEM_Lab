import java.util.Scanner;
public class primeNo{
	public static void main(String args[]){
		System.out.println();
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter n: ");
		int n = sc.nextInt();
		System.out.println();
		System.out.println("Prime number from 1 to " + n);
		
		
		for(int i = 2; i <= n; i++){
			boolean isPrime = true;
			for(int j = 2; j <= i/2; j++){
				if(i % j == 0){
					isPrime = false;
					break;
				}
			}
			if(isPrime == true){
				System.out.print(i + " ");
			}	
		}
		System.out.println();
		System.out.println();
		
	}
}