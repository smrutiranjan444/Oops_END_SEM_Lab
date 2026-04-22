import java.util.Scanner;
public class prime{
	
	public static boolean isPrime(int num){
		int number = num;
		if(num < 2){
			System.out.println(num + " is not a prime number.");
			return false;
		}
		boolean prime = true;
		for(int i = 2; i*i <= num; i++){
			if(num % i == 0){
				prime = false;
				break;
			}
		}
		if(prime){
			System.out.println(num + " is a prime number");
			return true;	
		}
		
		System.out.println(num + " is not a prime number");
		return false;
		
		
	}
	
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println();
		
		System.out.print("Enter a number: ");
		int num = sc.nextInt();
		
		isPrime(num);
		System.out.println();
		sc.close();
	}
}
