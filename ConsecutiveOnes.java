import java.util.Scanner;

public class ConsecutiveOnes {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a decimal number: ");
        int num = sc.nextInt();

        int n = num;
        String binary = "";

        if (n == 0) {
            binary = "0";
        }

        while (n > 0) {
            int remainder = n % 2;
            binary = remainder + binary;
            n = n / 2;
        }

        System.out.println("Binary number = " + binary);

        int count = 0;
        int maxCount = 0;

        for (int i = 0; i < binary.length(); i++) {

            if (binary.charAt(i) == '1') {
                count++;

                if (count > maxCount) {
                    maxCount = count;
                }
            } else {
                count = 0;
            }
        }

        System.out.println("Maximum consecutive 1s = " + maxCount);

        sc.close();
    }
}