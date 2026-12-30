import java.util.Scanner;

public class HexEvenOdd {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a hexadecimal number: ");
        String hex = sc.nextLine();

        char last = hex.charAt(hex.length() - 1);

        int value = 0;

        if (last >= '0' && last <= '9') {
            value = last - '0';
        } 
        else if (last >= 'A' && last <= 'F') {
            value = last - 'A' + 10;
        } 
        else if (last >= 'a' && last <= 'f') {
            value = last - 'a' + 10;
        }

        if (value % 2 == 0) {
            System.out.println("The decimal value is Even.");
        } else {
            System.out.println("The decimal value is Odd.");
        }

        sc.close();
    }
}