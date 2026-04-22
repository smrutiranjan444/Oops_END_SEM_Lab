import java.util.*;

// Abstract Base Class
abstract class Employee {

    protected int employeeID;
    protected String name;
    protected String department;
    protected String dob;
    protected String designation;
    protected int yearOfJoining;
    protected String phoneNumber;

    // Constructor
    public Employee(int employeeID, String name, String department,
                    String dob, String designation,
                    int yearOfJoining, String phoneNumber) {
        this.employeeID = employeeID;
        this.name = name;
        this.department = department;
        this.dob = dob;
        this.designation = designation;
        this.yearOfJoining = yearOfJoining;
        this.phoneNumber = phoneNumber;
    }

    // Getters and Setters
    public int getEmployeeID() { return employeeID; }
    public void setEmployeeID(int employeeID) { this.employeeID = employeeID; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public int getYearOfJoining() { return yearOfJoining; }
    public void setYearOfJoining(int yearOfJoining) { this.yearOfJoining = yearOfJoining; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    // Method to print details
    public void printDetails() {
        System.out.println("\nEmployee ID: " + employeeID);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("DOB: " + dob);
        System.out.println("Designation: " + designation);
        System.out.println("Year Of Joining: " + yearOfJoining);
        System.out.println("Phone: " + phoneNumber);
    }

    // Abstract method
    public abstract void showExtraDetails();
}


// Faculty Class
class Faculty extends Employee {

    private List<String> subjects = new ArrayList<>();
    private List<String> labs = new ArrayList<>();

    public Faculty(int employeeID, String name, String department,
                   String dob, String designation,
                   int yearOfJoining, String phoneNumber) {
        super(employeeID, name, department, dob, designation, yearOfJoining, phoneNumber);
    }

    // Add subject
    public void addSubject(String subject) {
        subjects.add(subject);
    }

    // Add lab
    public void addLab(String lab) {
        labs.add(lab);
    }

    // Getters
    public List<String> getSubjects() { return subjects; }
    public List<String> getLabs() { return labs; }

    @Override
    public void showExtraDetails() {
        System.out.println("Subjects: " + subjects);
        System.out.println("Labs: " + labs);
    }
}


// OfficeStaff Class
class OfficeStaff extends Employee {

    private List<String> skills = new ArrayList<>();

    public OfficeStaff(int employeeID, String name, String department,
                       String dob, String designation,
                       int yearOfJoining, String phoneNumber) {
        super(employeeID, name, department, dob, designation, yearOfJoining, phoneNumber);
    }

    // Add skill
    public void addSkill(String skill) {
        skills.add(skill);
    }

    // Getter
    public List<String> getSkills() {
        return skills;
    }

    @Override
    public void showExtraDetails() {
        System.out.println("Skills: " + skills);
    }
}


// Test Class (Main)
public class Q3 {

    public static void main(String[] args) {

        // Creating Faculty objects
        Faculty f1 = new Faculty(101, "Rahul", "CSE", "01-01-1990", "Professor", 2015, "9876543210");
        f1.addSubject("Data Structures");
        f1.addSubject("Algorithms");
        f1.addLab("DS Lab");

        Faculty f2 = new Faculty(102, "Anita", "IT", "05-06-1992", "Assistant Professor", 2018, "9123456780");
        f2.addSubject("DBMS");
        f2.addLab("DBMS Lab");

        // Creating OfficeStaff objects
        OfficeStaff o1 = new OfficeStaff(201, "Suresh", "Admin", "10-03-1985", "Clerk", 2010, "9988776655");
        o1.addSkill("Typing");
        o1.addSkill("Documentation");

        OfficeStaff o2 = new OfficeStaff(202, "Ramesh", "Maintenance", "15-07-1980", "Technician", 2008, "9871234567");
        o2.addSkill("Electrical");
        o2.addSkill("Repairing");

        OfficeStaff o3 = new OfficeStaff(203, "Pooja", "Accounts", "20-09-1995", "Accountant", 2020, "9012345678");
        o3.addSkill("Tally");
        o3.addSkill("Excel");

        // Polymorphism
        Employee[] employees = {f1, f2, o1, o2, o3};

        // Display details
        for (Employee e : employees) {
            e.printDetails();
            e.showExtraDetails();
        }

        System.out.println();
    }
}