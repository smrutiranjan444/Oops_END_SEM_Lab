import java.util.Scanner;

class CarRental{
	//Class Member
	int carID;
	String carType;
	float rent;
	
	//method to get car id and type
	void getCar(int id, String type){
		carID = id;
		carType = type;
	}
	// method to find the rent of car based on their car type
	float getRent(){
		if(carType.equalsIgnoreCase("Small Car")){
			rent = 1000;
		}
		else if(carType.equalsIgnoreCase("Van")){
			rent = 800;
		}
		else if(carType.equalsIgnoreCase("SUV")){
			rent = 2500;
		}else{
			rent = 0;
			System.out.println("Car is not available.");	
		}
		return rent;
	}
	//Method to Display Car Details  
	void showCar(){
		System.out.println("Car ID   : " + carID);
		System.out.println("Car Type : " + carType);
		System.out.println("Car Rent : " + rent);
	}
}

public class Q1 {
	public static void main(String[] args){
		System.out.println();
		Scanner sc = new Scanner(System.in);
		CarRental car1 = new CarRental();
		
		System.out.print("Enter Car ID: ");
		int id = sc.nextInt();
		sc.nextLine();
		
		System.out.print("Enter Car Type: ");
		String type = sc.nextLine();
		
		car1.getCar(id, type);
		car1.getRent();
		
		System.out.println();
		car1.showCar();
		System.out.println();
		
	}
}
