import java.util.Scanner;
class Rectangle{
	int length;
	int breadth;
	
	//Constructor having no parameter
	Rectangle(){
		length = 0;
		breadth = 0;
	}
	
	//Constructor having two parameters
	Rectangle(int l, int b){
		length = l;
		breadth = b;
	}
	
	//Constructor having one parameter 
	Rectangle(int side){
		length = side;
		breadth = side;
	}
	
	//method to calculate area of rectangle
	void area(){
	int ar = length * breadth;
		System.out.println("Area of rectangle: " + ar);
	}
	
}

public class Q3 {
	public static void main(String[] args){
		System.out.println();
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the length of Rectangle: ");
		int l = sc.nextInt();
			
		System.out.print("Enter the breadth of Rectangle: ");
		int b = sc.nextInt();
		
		//Calls the constructor which has no parameter
		Rectangle rec1 = new Rectangle();
		rec1.area();
		
		//Calls the constructor which has two parameter
		Rectangle rec2 = new Rectangle(l,b);
		rec2.area();
		
		//Calls the constructor which has one parameter
		Rectangle rec3 = new Rectangle(4);
		rec3.area();
		System.out.println("");
		
		
	}
}
