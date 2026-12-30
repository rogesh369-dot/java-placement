
import java.util.Scanner;

public class OctalToHex {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an Octal Number: ");
        String octal = sc.nextLine();

        int decimal = Integer.parseInt(octal, 8);

        String hex = Integer.toHexString(decimal).toUpperCase();

        System.out.println("Hexadecimal Number: " + hex);

        sc.close();
    }
}
