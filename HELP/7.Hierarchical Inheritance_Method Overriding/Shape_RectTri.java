import java.util.Scanner;
//Parent Class
class Shape{
	
	double calculateArea(){
		return 0;
	}
	
}

//Subclass of Shape Class
class Rectangle extends Shape {
	int length;
	int width;
	
	void getData(Scanner sc){
		
		System.out.print("Enter length: ");
		length = sc.nextInt();
		
		System.out.print("Enter width: ");
		width = sc.nextInt();
		
	}
	
	@Override
	double calculateArea(){
		return length * width;
	}
}

//Subclass of Shape Class
class Triangle extends Shape {
	double base;
	double height;
	
	void getData(Scanner sc){
		
		System.out.print("Enter base: ");
		base = sc.nextDouble();
		
		System.out.print("Enter height: ");
		height = sc.nextDouble();
	}
	
	@Override
	double calculateArea(){
		return 0.5 * base * height;
	}
}



public class Q8 {
	public static void main(String[] args){
		System.out.println("");
		Scanner sc = new Scanner(System.in);
		
		Shape s1 = new Shape(); // Object of Shape class
		System.out.println("Area of Shape: " + s1.calculateArea());
		System.out.println("");
		
		Rectangle r1 = new Rectangle(); // Object of Rectangle class
		r1.getData(sc);
		System.out.println("Area of Rectangle: " + r1.calculateArea());
		System.out.println("");
		
		Triangle t1 = new Triangle(); // Object of Triangle class
		t1.getData(sc);
		System.out.println("Area of Triangle: " + t1.calculateArea());
		
		System.out.println("");
		sc.close();
	}
}
