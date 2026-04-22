import java.util.Scanner;

class Employee{
	//Class Members
	String eName;
	int yoe;
	String address;
	
	//Method to get details of employee
	void getDetails(){
		System.out.println("");
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Employee Name: ");
		eName = sc.nextLine();
		
		System.out.print("Enter Year of Joining: ");
		yoe = sc.nextInt();
		
		sc.nextLine();
		System.out.print("Enter Address: ");
		address = sc.nextLine();
	}
	//method to display details of employee
	void display(){
		
	System.out.println(eName + " \t" + yoe + "  \t\t" + address);
	
	}
}

public class Q5 {
	public static void main(String[] args){
		Employee e1 = new Employee();
		Employee e2 = new Employee();
		Employee e3 = new Employee();
		
		e1.getDetails();
		e2.getDetails();
		e3.getDetails();
		
		
		System.out.println("\nName \tYear of Joining \t Address");
		
		
		e1.display();
		e2.display();
		e3.display();
		System.out.println();
		
		
	}
}

