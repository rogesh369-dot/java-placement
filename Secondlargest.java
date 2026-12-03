import java.util.Scanner;

public class Secondlargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        System.out.println("Enter the number:");

        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        int largest = Integer.MIN_VALUE;
        int secondlargest = Integer.MIN_VALUE;

        for (int i = 0; i < 5; i++) {

            if (arr[i] > largest) {
                secondlargest = largest;
                largest = arr[i];
            }

            else if (arr[i] > secondlargest && arr[i] < largest) {
                secondlargest = arr[i];
            }
        }

        System.out.println("Second largest number is: " + secondlargest);
        sc.close();
    }
}