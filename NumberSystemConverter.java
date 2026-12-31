
import java.util.Scanner;

public class NumberSystemConverter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a decimal number: ");
        int num = sc.nextInt();

        System.out.println("\n--- Number System Converter ---");
        System.out.println("1. Binary");
        System.out.println("2. Octal");
        System.out.println("3. Hexadecimal");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        int temp = num;
        String result = "";

        switch (choice) {

            case 1:
                
                while (temp > 0) {
                    int rem = temp % 2;
                    result = rem + result;
                    temp = temp / 2;
                }
                System.out.println("Binary: " + result);
                break;

            case 2:
               
                while (temp > 0) {
                    int rem = temp % 8;
                    result = rem + result;
                    temp = temp / 8;
                }
                System.out.println("Octal: " + result);
                break;

            case 3:
              
                char hex[] = "0123456789ABCDEF".toCharArray();

                while (temp > 0) {
                    int rem = temp % 16;
                    result = hex[rem] + result;
                    temp = temp / 16;
                }
                System.out.println("Hexadecimal: " + result);
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}
