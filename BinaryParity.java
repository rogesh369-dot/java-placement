import java.util.Scanner;

public class BinaryParity {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a decimal number: ");
        int num = sc.nextInt();

        int n = num;
        String binary = "";
        int count = 0;

        if (n == 0) {
            binary = "0";
        }

        while (n > 0) {
            int remainder = n % 2;

            binary = remainder + binary;

            if (remainder == 1) {
                count++;
            }

            n = n / 2;
        }

        System.out.println("Binary equivalent = " + binary);

        if (count % 2 == 0) {
            System.out.println("Number of 1s is Even");
        } else {
            System.out.println("Number of 1s is Odd");
        }

        System.out.println("Total number of 1s = " + count);

        sc.close();
    }
}