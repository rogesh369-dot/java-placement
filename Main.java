import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        int b1 = sc.nextInt();

        System.out.print("Enter second binary number: ");
        int b2 = sc.nextInt();

        // Convert binary to decimal manually
        int d1 = 0, d2 = 0, p = 1;

        while (b1 > 0) {
            int r = b1 % 10;
            d1 = d1 + r * p;
            p = p * 2;
            b1 = b1 / 10;
        }

        p = 1;
        while (b2 > 0) {
            int r = b2 % 10;
            d2 = d2 + r * p;
            p = p * 2;
            b2 = b2 / 10;
        }

        // Addition
        int sum = d1 + d2;

        // Convert decimal sum to octal manually
        int octal = 0, place = 1;

        while (sum > 0) {
            int rem = sum % 8;
            octal = octal + rem * place;
            place = place * 10;
            sum = sum / 8;
        }

        System.out.println("Octal result = " + octal);

        sc.close();
    }
}