import java.util.Scanner;

public class BinaryAddition {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        int a = sc.nextInt();

        System.out.print("Enter second binary number: ");
        int b = sc.nextInt();

        int carry = 0;
        int result = 0;
        int place = 1;

        while (a > 0 || b > 0 || carry > 0) {

            int bit1 = a % 10;
            int bit2 = b % 10;

            int sum = bit1 + bit2 + carry;

            int bit = sum % 2;
            carry = sum / 2;

            result = result + bit * place;

            place = place * 10;

            a = a / 10;
            b = b / 10;
        }

        System.out.println("Binary Sum = " + result);

        sc.close();
    }
}