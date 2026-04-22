import java.util.Scanner;

class Date {

    private int day;
    private int month;
    private int year;

    // Constructor
    Date(int d, int m, int y) {
        day = d;
        month = m;
        year = y;
    }

    // Check leap year
    boolean isLeapYear() {
        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0)
            return true;
        return false;
    }

    // Get number of days in a month
    int daysInMonth() {
        switch (month) {
            case 1: case 3: case 5: case 7:
            case 8: case 10: case 12:
                return 31;
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                return isLeapYear() ? 29 : 28;
            default:
                return -1; // Invalid month
        }
    }

    // Validate date
    boolean isValidDate() {
        if (month < 1 || month > 12)
            return false;

        if (day < 1 || day > daysInMonth())
            return false;

        return true;
    }

    // Method to get next day
    void nextDay() {
        
        if (!isValidDate()) {
            System.out.println("❌ Invalid Date!");
            return;
        }

        day++;

        if (day > daysInMonth()) {
            day = 1;
            month++;

            if (month > 12) {
                month = 1;
                year++;
            }
        }

        System.out.println("➡️ Next Date: " + day + "/" + month + "/" + year);
    }

    // Display date
    void displayDate() {
        System.out.println();
        System.out.println("📅 Given Date: " + day + "/" + month + "/" + year);
    }
}

// Main Class
public class Q2 {
    public static void main(String[] args) {
        System.out.println();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Day: ");
        int d = sc.nextInt();

        System.out.print("Enter Month: ");
        int m = sc.nextInt();

        System.out.print("Enter Year: ");
        int y = sc.nextInt();

        Date date = new Date(d, m, y);

        date.displayDate();
        date.nextDay();

        System.out.println();
        sc.close();
    }
}
