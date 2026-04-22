import java.util.Scanner;
public class Q3{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println();
		System.out.print("Enter a range from 1 to ");
		int n = sc.nextInt();
		int sum = 0;
		int count = 0;
		System.out.println("Armstrong Number from 1 to " + n);
		
		for(int i = 1; i <= n; i++){
			int original = i;
			int temp = i;
			
			while(temp > 0){
				count++;
				temp /= 10; 
			}
			
			temp = i;
			
			while(temp > 0){
				int dig = temp % 10;
				sum += (int) Math.pow(dig, count);
				temp /= 10;
			}
			
			if(original == sum){
				System.out.print(original + " ");
			}else{
				sum = 0;
				count = 0;
			}
		}
		System.out.println();
		System.out.println();
		sc.close();
	}
}
