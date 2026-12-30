import java.util.Scanner;

public class BinaryOverflow {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String a = sc.nextLine();

        System.out.print("Enter second binary number: ");
        String b = sc.nextLine();

        System.out.print("Enter fixed bit size: ");
        int size = sc.nextInt();

        int carry = 0;
        String result = "";

        if (a.length() > size || b.length() > size) {
            System.out.println("Numbers exceed the fixed bit size.");
            sc.close();
            return;
        }

        while (a.length() < size) {
            a = "0" + a;
        }

        while (b.length() < size) {
            b = "0" + b;
        }

        for (int i = size - 1; i >= 0; i--) {

            int bit1 = a.charAt(i) - '0';
            int bit2 = b.charAt(i) - '0';

            int sum = bit1 + bit2 + carry;

            result = (sum % 2) + result;

            carry = sum / 2;
        }

        System.out.println("Binary Sum = " + result);

        if (carry == 1) {
            System.out.println("Overflow has occurred.");
        } else {
            System.out.println("No overflow occurred.");
        }

        sc.close();
    }
}