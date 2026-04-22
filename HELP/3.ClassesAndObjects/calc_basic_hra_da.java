import java.util.Scanner;

class Employee {
	//Employee class member
	int empNo;
	String eName;
	float basic, hra, da;
	float netPay;
	
	//method to calculate Net Pay of Employee
	float calculate(){
		netPay = basic + hra + da;
		return netPay;
	}
	
	//method to get all employee details
	void havedata(){
		System.out.println("");
		
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Employee Number: ");
		empNo = sc.nextInt();
		
		sc.nextLine();
		System.out.print("Enter Employee Name: ");
		eName = sc.nextLine();
		
		System.out.print("Enter Basic Salary: ");
		basic = sc.nextFloat();
		
		System.out.print("Enter House Rent Allownace: ");
		hra = sc.nextFloat();
		
		System.out.print("Enter Dearness Allowance: ");
		da = sc.nextFloat();
		
		//Calculate NetPay 
		calculate();
	}
	
	//method to display Employee Details
	void displayData(){
		System.out.println();
		
		
		System.out.println("-----Employee Details-------");
		System.out.println();
		
		
		System.out.println("Employee Number      : " + empNo);
		System.out.println("Employee Name        : " + eName);
		System.out.println("Basic Salary         : " + basic);
		System.out.println("House Rent Allownace : " + hra);
		System.out.println("Dearness Allowance   : " + da);
		System.out.println("Total Salary         : " + netPay);
		System.out.println();
		
		
		
	}
	
}

public class Q3 {
	public static void main(String[] args){
		
		Employee e1 = new Employee();
		e1.havedata();
		e1.displayData();
		
	}
}
