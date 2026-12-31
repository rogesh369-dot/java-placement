
import java.util.Scanner;

public class StudentMarksProcessing {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int marks;
        int sum = 0;
        int count = 0;

        for (int i = 1; i <= 10; i++) {

            System.out.print("Enter marks of student " + i + ": ");
            marks = sc.nextInt();

            if (marks == -1) {
                break;
            }

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks! Skipping...");
                continue;
            }

            sum = sum + marks;
            count++;
        }

        if (count > 0) {
            double average = (double) sum / count;

            System.out.println("\nTotal valid students: " + count);
            System.out.println("Total marks: " + sum);
            System.out.println("Average marks: " + average);
        } else {
            System.out.println("No valid marks entered.");
        }

        sc.close();
    }
}
