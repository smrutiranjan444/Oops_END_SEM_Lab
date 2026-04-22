import java.util.Scanner;

class Clock {

    private int hours;
    private int minutes;
    private int seconds;
    private String period;

    // Constructor
    Clock(int h, int m, int s) {
        hours = h;
        minutes = m;
        seconds = s;
    }

    // Check validity of time
    boolean isValidTime() {
        return (hours >= 0 && hours <= 23 &&
                minutes >= 0 && minutes <= 59 &&
                seconds >= 0 && seconds <= 59);
    }

    // Set AM/PM
    void setAMPM() {
        if (hours < 12)
            period = "AM";
        else
            period = "PM";
    }

    // Display time
    void displayTime() {
        System.out.println();
        if (!isValidTime()) {
            System.out.println("❌ Invalid Time Entered!");
            return;
        }

        setAMPM();

        int displayHour = hours;
        if (hours == 0)
            displayHour = 12;
        else if (hours > 12)
            displayHour = hours - 12;

        System.out.println("✅ Valid Time");
        System.out.println("Time is: " + displayHour + " : "
                + minutes + " : " + seconds + " " + period);
    }
}

// Main class
public class Q1 {
    public static void main(String[] args) {
        System.out.println();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Hours (0-23): ");
        int h = sc.nextInt();

        System.out.print("Enter Minutes (0-59): ");
        int m = sc.nextInt();

        System.out.print("Enter Seconds (0-59): ");
        int s = sc.nextInt();

        Clock clock = new Clock(h, m, s);
        clock.displayTime();
        System.out.println();
        sc.close();
    }
}
