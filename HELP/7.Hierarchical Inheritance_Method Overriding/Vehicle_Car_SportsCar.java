//Parent Class
class Vehicle{
	
	void start(){
		System.out.println("Vehicle Started...");
	}
	
}

//Subclass of vehicle
class Car extends Vehicle {
	
	void drive(){
		System.out.println("Car driving.....");
	}
}

//Subclass of Car
class SportsCar extends Car {
	@Override
	void drive(){
		System.out.println("SportsCar driving driving fast....");
	}
}



public class Q2 {
	public static void main(String[] args){
		System.out.println("");
		
		Vehicle v1 = new Vehicle(); // Object of Vehicle class
		v1.start();
		
		Car c1 = new Car(); // Object of Car class
		c1.start();
		c1.drive();
		
		SportsCar s1 = new SportsCar(); // Object of SportsCar class
		s1.start();
		s1.drive();
		System.out.println("");
	}
}
