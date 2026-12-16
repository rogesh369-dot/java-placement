
import java.util.Arrays;

public class SheetIntegrity {
    public static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    public static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {
        Object[][] sheet1 = {
            {"Ravi", 85, 95.5},
            {"Arun", 90, 88.5},
            {"Math", new Object[]{100, "Pass"}}
        };

        Object[][] sheet2 = {
            {"Ravi", 85, 95.5},
            {"Arun", 90, 88.5},
            {"Math", new Object[]{100, "Pass"}}
        };

        boolean result = areSheetsEqual(sheet1, sheet2);
        System.out.println("Are sheets equal? " + result);
        int digest1 = sheetDigest(sheet1);
        int digest2 = sheetDigest(sheet2);
        System.out.println("Sheet 1 Digest: " + digest1);
        System.out.println("Sheet 2 Digest: " + digest2);
        System.out.println("Are digests equal? " + (digest1 == digest2));
    }
}
