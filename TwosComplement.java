import java.util.Scanner;

public class TwosComplement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a binary number: ");
        String binary = sc.nextLine();

        String ones = "";
        String twos = "";
        int carry = 1;

        for (int i = 0; i < binary.length(); i++) {

            if (binary.charAt(i) == '0') {
                ones = ones + "1";
            } else {
                ones = ones + "0";
            }
        }

        System.out.println("1's Complement = " + ones);

        for (int i = ones.length() - 1; i >= 0; i--) {

            int bit = (ones.charAt(i) - '0') + carry;

            twos = (bit % 2) + twos;

            carry = bit / 2;
        }

        System.out.println("2's Complement = " + twos);

        String result = "";
        carry = 0;

        for (int i = binary.length() - 1; i >= 0; i--) {

            int bit1 = binary.charAt(i) - '0';
            int bit2 = twos.charAt(i) - '0';

            int sum = bit1 + bit2 + carry;

            result = (sum % 2) + result;

            carry = sum / 2;
        }

        System.out.println("Addition Result = " + result);
        System.out.println("Final Carry = " + carry);

        if (result.equals("00000000".substring(0, binary.length()))) {
            System.out.println("Verification Successful!");
        } else {
            System.out.println("Verification Failed!");
        }

        sc.close();
    }
}