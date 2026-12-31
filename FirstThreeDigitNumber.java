
public class FirstThreeDigitNumber {
    public static void main(String[] args) {

        for (int num = 100; num <= 999; num++) {

            if (num % 7 != 0 || num % 11 != 0) {
                continue;
            }

            System.out.println("First three-digit number divisible by 7 and 11: " + num);

            break;
        }
    }
}
