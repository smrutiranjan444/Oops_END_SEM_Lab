import java.util.Scanner;

//Parent Class
class Person {
	String name;
	int age;
	
	//Method to get data from user
	void getData() {
		Scanner sc =  new Scanner(System.in);
		
		System.out.print("Enter Name: ");
		name = sc.nextLine();
		
		System.out.print("Enter age: ");
		age = sc.nextInt();
	}
	
	//Method to display Person data
	void display(){
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("");
		
		
	}
}


// Child Class
class Employee extends Person {
	double salary;
	
	@Override
	//Method to get user input (overriden)
	void getData(){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Employee's Name: ");
		name = sc.nextLine();
		
		System.out.print("Enter Employee's Age: ");
		age = sc.nextInt();
		
		System.out.print("Enter Employee's Salary: ");
		salary = sc.nextDouble();
	}
	
	@Override
	//Method to display Employee data
	void display() {
		System.out.println("Name of Employee: " + name);
		System.out.println("Age of Employee: " + age);
		System.out.println("Salary of Employee: " + salary);
		System.out.println("");
		
	}
	
}

//Child Class
class Manager extends Employee {
	String department;
	
	@Override
	//Method to get user input (overriden)
	void getData(){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Manager's Name: ");
		name = sc.nextLine();
		
		System.out.print("Enter Manager's Age: ");
		age = sc.nextInt();
		
		System.out.print("Enter Manager's Salary: ");
		salary = sc.nextDouble();
		
		sc.nextLine();
		System.out.print("Enter Manager's Department: ");
		department = sc.nextLine();
	}
	
	@Override
	void display() {
		System.out.println("Name of Manager: " + name);
		System.out.println("Age of Manager: " + age);
		System.out.println("Salary of Manager: " + salary);
		System.out.println("Department of Manager: " + department);
		System.out.println("");
	
	}
}


public class Q3 {
	public static void main(String[] args){
	
		System.out.println("");		
		//Person Object
		Person p = new Person();
		p.getData();
		System.out.println("\nPerson Details....");
		p.display();
		
		//Employee Object
		Employee e = new Employee();
		e.getData();
		System.out.println("\nEmployee Details..");
		e.display();
		
		//Department Object
		Manager m = new Manager();
		m.getData();
		System.out.println("\nManager Details");
		m.display();
	
	}
}
