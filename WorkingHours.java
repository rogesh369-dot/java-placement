
import java.util.Scanner;

public class WorkingHours {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter day number (1-7): ");
        int day = sc.nextInt();

        switch (day) {

            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("Weekday");
                System.out.println("Working Hours: 9 AM to 5 PM");
                break;

            case 6:
                System.out.println("Saturday");
                System.out.println("Working Hours: 9 AM to 1 PM");
                break;

            case 7:
                System.out.println("Sunday");
                System.out.println("Holiday - No Working Hours");
                break;

            default:
                System.out.println("Invalid day number! Enter 1 to 7.");
        }

        sc.close();
    }
}
