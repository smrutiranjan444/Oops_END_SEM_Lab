class Vehicle{
	
	void start(){
		System.out.println("Vehicle Started...");
	}
	
}

class Car extends Vehicle {
	
	void start(){
		System.out.println("Car Started.....");
	}
}


public class Q1 {
	public static void main(String[] args){
		System.out.println("");
		
		Vehicle v1 = new Vehicle();
		v1.start();
		
		Car c1 = new Car();
		c1.start();
		System.out.println("");
	}
}
