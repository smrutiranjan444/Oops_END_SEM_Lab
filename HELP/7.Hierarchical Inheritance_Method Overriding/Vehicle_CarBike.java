//Parent Class
class Vehicle{
	
	void drive(){
		System.out.println("Driving a vehicle...");
	}
	
}

//Subclass of vehicle
class Car extends Vehicle {
	@Override
	void drive(){
		System.out.println("Driving a car.....");
	}
}

//Subclass of Vehicle
class Bike extends Vehicle {
	@Override
	void drive(){
		System.out.println("Driving a bike....");
	}
}



public class Q6 {
	public static void main(String[] args){
		System.out.println("");
		
		Vehicle v1 = new Vehicle(); // Object of Vehicle class
		v1.drive();
		
		Car c1 = new Car(); // Object of Car class
		c1.drive();
		
		Bike b1 = new Bike(); // Object of SportsCar class
		b1.drive();
		System.out.println("");
	}
}
