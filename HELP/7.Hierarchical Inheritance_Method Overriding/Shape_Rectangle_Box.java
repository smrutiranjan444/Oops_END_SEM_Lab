import java.util.Scanner;
//Parent Class
class Shape{
	
	void getArea(){
		System.out.println("Area of shape: 0");
		System.out.println("");
		
		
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
	void getArea(){
	int area = length * width;
		System.out.println("Area of rectangle: " + area);
		System.out.println("");

	}
}

//Subclass of Rectangle Class
class Box extends Rectangle {
	int height;
	
	void getData(Scanner sc){
		
		super.getData(sc);
		
		System.out.print("Enter height: ");
		height = sc.nextInt();
	}
	
	@Override
	void getArea(){
		int l = length;
		int w = width;
		int h = height;
		int area = 2*(l*w + l*h + w*h);
		System.out.println("Surface Area of Box: " + area);
	}
}



public class Q3 {
	public static void main(String[] args){
		System.out.println("");
		Scanner sc = new Scanner(System.in);
		
		Shape s1 = new Shape(); // Object of Shape class
		s1.getArea();
		
		Rectangle r1 = new Rectangle(); // Object of Rectangle class
		r1.getData(sc);
		r1.getArea();
		
		Box b1 = new Box(); // Object of Box class
		b1.getData(sc);
		b1.getArea();
	
		System.out.println("");
		sc.close();
	}
}
