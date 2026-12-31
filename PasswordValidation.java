
import java.util.Scanner;

public class PasswordValidation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String correctPassword = "Java123";

        for (int i = 1; i <= 3; i++) {

            System.out.print("Enter password: ");
            String password = sc.nextLine();

            if (password.equals(correctPassword)) {
                System.out.println("Login Successful!");
                break;
            } else {
                System.out.println("Incorrect Password!");
            }

            if (i == 3) {
                System.out.println("Maximum attempts reached!");
                System.out.println("Access Denied!");
            }
        }

        sc.close();
    }
}
