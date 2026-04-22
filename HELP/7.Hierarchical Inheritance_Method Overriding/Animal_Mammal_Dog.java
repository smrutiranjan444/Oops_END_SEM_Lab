//Parent Class
class Animal{
	void makeSound(){
		System.out.println("Animal makes a sound...");
	}
}

//Subclass of Animal class
class Mammal extends Animal{
	void giveBirth(){
		System.out.println("Giving Birth...");
	}
}

//Subclass of Mammal Class
class Dog extends Mammal{
	@Override
	void makeSound(){
		System.out.println("Woof!!!");
	}
}

public class Q1{
	public static void main(String[] args){
		System.out.println("");
		
		Animal a = new Animal(); // Object of Animal class
		a.makeSound();
		
		Mammal m = new Mammal(); // Object of Mammal Class 
		m.makeSound();
		m.giveBirth();
		
		Dog d = new Dog(); // Object of Dog Class
		d.makeSound();
		d.giveBirth();
		System.out.println("");
		
		
	}
}
