
import java.util.Scanner;

public class PrimeNumberSearch {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter starting limit: ");
        int start = sc.nextInt();

        System.out.print("Enter ending limit: ");
        int end = sc.nextInt();

        System.out.println("Prime numbers between " + start + " and " + end + ":");

        for (int num = start; num <= end; num++) {

            if (num > end) {
                break;
            }

            if (num < 2) {
                continue;
            }

            boolean prime = true;

            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) {
                    prime = false;
                    break;
                }
            }

            if (!prime) {
                continue;
            }

            System.out.print(num + " ");
        }

        sc.close();
    }
}
