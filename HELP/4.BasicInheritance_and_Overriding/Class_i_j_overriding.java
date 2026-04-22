import java.util.Scanner;

//Parent Class
class Number {
	int i;
	
	void getNum(){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the value of i: ");
		i = sc.nextInt(); 		
	}
	
	void printNum(){
		System.out.println("The value of i is: " + i);
	}
}

//Child Class
class Integer extends Number {
	int j;
	
	void getNum(){
		System.out.println();
		
		super.getNum(); // get value of i from parent class
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the value of j: ");
		j = sc.nextInt(); 		
	}
	
	void printNum(){
		System.out.println("");
		
		super.printNum(); // print value of i from parent class
		
		System.out.println("The value of j is: " + j);
	}
}

public class Q2{
	public static void main(String[] args){
		
	Integer x = new Integer();
	x.getNum();
	x.printNum();
	System.out.println("");
	
	
	}
}
