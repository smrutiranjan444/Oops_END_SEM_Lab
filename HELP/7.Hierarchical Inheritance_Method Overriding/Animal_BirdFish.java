//Parent Class
class Animal{
	void move(){
		System.out.println("The Animal is moving...");
	}
}

//Subclass of Animal
class Bird extends Animal{
	@Override
	void move(){
		System.out.println("The bird is flying...");
	}
}

//Subclass of Animal
class Fish extends Animal{
	@Override
	void move(){
		System.out.println("The fish is swimming...");
	}
}

public class Q7{
	public static void main(String[] args){
		System.out.println("");
		
		Animal a = new Animal(); // Object of Animal class
		a.move();
		
		Bird b = new Bird(); // Object of Bird Class 
		b.move();
		
		Fish f = new Fish(); // Object of Fish Class
		f.move();
		System.out.println("");
		
	}
}
