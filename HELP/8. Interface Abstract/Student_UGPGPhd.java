import java.util.Scanner;

abstract class Student {
    protected String name;
    protected String regNo;
    protected String fatherName;
    protected String currAddress;
    protected String permaAddress;
    protected long phoneNo;
    protected String emailID;

    // Abstract method (forces subclasses to implement)
    abstract void courseDetails();

    // Get Data
    void getData(Scanner sc) {
        System.out.print("Enter Student Name: ");
        name = sc.nextLine();

        System.out.print("Enter Registration Number: ");
        regNo = sc.nextLine();

        System.out.print("Enter Father's Name: ");
        fatherName = sc.nextLine();

        System.out.print("Enter Current Address: ");
        currAddress = sc.nextLine();

        System.out.print("Enter Permanent Address: ");
        permaAddress = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        phoneNo = sc.nextLong();
        sc.nextLine();

        System.out.print("Enter Email ID: ");
        emailID = sc.nextLine();
    }

    // Display Data
    void displayData() {
        System.out.println("\n--- Student Details ---");
        System.out.println("Name: " + name);
        System.out.println("Reg No: " + regNo);
        System.out.println("Father Name: " + fatherName);
        System.out.println("Current Address: " + currAddress);
        System.out.println("Permanent Address: " + permaAddress);
        System.out.println("Phone: " + phoneNo);
        System.out.println("Email: " + emailID);
    }

    // Getters and Setters
    public String getName(){
    	return name; 
    }
    public void setName(String name){ 
    	this.name = name; 
    }
    
	  public String getRegNo() {
    	return regNo; 
    }
    public void setRegNo(String regNo) { 
    	this.regNo = regNo; 
    }

    public String getFatherName() { 
    	return fatherName; 
    }
    public void setFatherName(String fatherName) { 
    	this.fatherName = fatherName; 
    }

    public String getCurrAddress() { 
    	return currAddress; 
    }
    public void setCurrAddress(String currAddress) { 
    	this.currAddress = currAddress; 
    }

    public String getPermaAddress() { 
    	return permaAddress; 
    }
    public void setPermaAddress(String permaAddress) { 
    	this.permaAddress = permaAddress; 
    }

    public long getPhoneNo() { 
    	return phoneNo; 
    }
    public void setPhoneNo(long phoneNo) { 
    	this.phoneNo = phoneNo; 
    }

    public String getEmailID() { 
    	return emailID; 
    }
    public void setEmailID(String emailID) { 
    	this.emailID = emailID; 
    }
}

// UG Student
class UGStudent extends Student {
    protected String degree;
    protected double marks;

    void courseDetails() {
        System.out.println("Course Type: Undergraduate");
        System.out.println("Degree: " + degree);
        System.out.println("Marks: " + marks);
    }

    void getData(Scanner sc) {
        super.getData(sc);

        System.out.print("Enter UG Degree: ");
        degree = sc.nextLine();

        System.out.print("Enter UG Marks: ");
        marks = sc.nextDouble();
        sc.nextLine();
    }
}

// PG Student
class PGStudent extends Student {
    protected String degree;
    protected double marks;

    void courseDetails() {
        System.out.println("Course Type: Postgraduate");
        System.out.println("Degree: " + degree);
        System.out.println("Marks: " + marks);
    }

    void getData(Scanner sc) {
        super.getData(sc);

        System.out.print("Enter PG Degree: ");
        degree = sc.nextLine();

        System.out.print("Enter PG Marks: ");
        marks = sc.nextDouble();
        sc.nextLine();
    }
}

// PhD Student
class PhDStudent extends Student {
    protected String degree;
    protected double marks;

    void courseDetails() {
        System.out.println("Course Type: PhD");
        System.out.println("Degree: " + degree);
        System.out.println("Marks: " + marks);
    }

    void getData(Scanner sc) {
        super.getData(sc);

        System.out.print("Enter PhD Degree: ");
        degree = sc.nextLine();

        System.out.print("Enter PhD Marks: ");
        marks = sc.nextDouble();
        sc.nextLine();
    }
}

// Main Class
public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student s;

        System.out.println("\n--- UG Student ---");
        s = new UGStudent();
        s.getData(sc);
        s.displayData();
        s.courseDetails();

        System.out.println("\n--- PG Student ---");
        s = new PGStudent();
        s.getData(sc);
        s.displayData();
        s.courseDetails();

        System.out.println("\n--- PhD Student ---");
        s = new PhDStudent();
        s.getData(sc);
        s.displayData();
        s.courseDetails();
        System.out.println("");

        sc.close();
    }
}
