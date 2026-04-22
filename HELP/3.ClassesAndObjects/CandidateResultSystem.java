import java.util.Scanner;

class Candidate {
    int RNo;
    String Name;
    float Score;
    String Remarks;

    // Method to assign remarks based on score
    void AssignRem() {
        if (Score >= 50) {
            Remarks = "Selected";
        } else {
            Remarks = "Not Selected";
        }
    }

    // Method to enter details
    void ENTER() {
        System.out.println();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll Number: ");
        RNo = sc.nextInt();

        sc.nextLine(); // consume newline
        System.out.print("Enter Name: ");
        Name = sc.nextLine();

        System.out.print("Enter Score: ");
        Score = sc.nextFloat();

        AssignRem(); // assign remarks
    }

    // Method to display details
    void DISPLAY() {
        System.out.println("\n----- Candidate Details -----");
        System.out.println("Roll Number : " + RNo);
        System.out.println("Name        : " + Name);
        System.out.println("Score       : " + Score);
        System.out.println("Remarks     : " + Remarks);
        System.out.println();
    }
}

public class Q4 {
    public static void main(String[] args) {
        Candidate c = new Candidate();
        c.ENTER();
        c.DISPLAY();
    }
}
