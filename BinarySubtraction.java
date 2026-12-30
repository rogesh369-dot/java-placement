import java.util.Scanner;

public class BinarySubtraction {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String a = sc.nextLine();

        System.out.print("Enter second binary number: ");
        String b = sc.nextLine();

        int n = Math.max(a.length(), b.length());

        while (a.length() < n) {
            a = "0" + a;
        }

        while (b.length() < n) {
            b = "0" + b;
        }

        String ones = "";

        for (int i = 0; i < n; i++) {
            if (b.charAt(i) == '0') {
                ones = ones + "1";
            } else {
                ones = ones + "0";
            }
        }

        String twos = "";
        int carry = 1;

        for (int i = n - 1; i >= 0; i--) {
            int bit = (ones.charAt(i) - '0') + carry;

            twos = (bit % 2) + twos;
            carry = bit / 2;
        }

        String result = "";
        carry = 0;

        for (int i = n - 1; i >= 0; i--) {
            int sum = (a.charAt(i) - '0')
                    + (twos.charAt(i) - '0') + carry;

            result = (sum % 2) + result;
            carry = sum / 2;
        }

        if (carry == 1) {
            System.out.println("Binary Difference = " + result);
        } else {
            System.out.println("Result is negative");

            String temp = "";
            carry = 1;

            for (int i = n - 1; i >= 0; i--) {
                int bit = (result.charAt(i) == '0') ? 1 : 0;
                int sum = bit + carry;

                temp = (sum % 2) + temp;
                carry = sum / 2;
            }

            System.out.println("Magnitude = " + temp);
        }

        sc.close();
    }
}