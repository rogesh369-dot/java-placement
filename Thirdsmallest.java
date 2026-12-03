import java.util.Scanner;

public class Thirdsmallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        System.out.println("Enter the number:");

        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        int third = Integer.MAX_VALUE;

        for (int i = 0; i < 5; i++) {

            if (arr[i] < first) {
                third = second;
                second = first;
                first = arr[i];
            }

            else if (arr[i] < second) {
                third = second;
                second = arr[i];
            }

            else if (arr[i] < third) {
                third = arr[i];
            }
        }

        System.out.println("Third smallest number is: " + third);
        sc.close();
    }
}