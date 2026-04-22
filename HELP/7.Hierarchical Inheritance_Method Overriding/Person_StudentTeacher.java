//Parent Class
class Person{
	//method
	void speak(){
		System.out.println("The person is speaking.");
	}
}

//Subclass of Person Class
class Student extends Person{
	@Override
	void speak(){
		System.out.println("The student is asking a question.");
	}
}

//Subclass of Person Class
class Teacher extends Person{
	@Override
	void speak(){
		System.out.println("The teacher is giving a lecture.");
	}
}

//Main Class
public class Q5{
	public static void main(String[] args){
		System.out.println("");
	
		Person p1 = new Person();
		p1.speak();
		
		Student s1 = new Student();
		s1.speak();
		
		Teacher t1 = new Teacher();
		t1.speak();
		
		System.out.println("");
	}
}
