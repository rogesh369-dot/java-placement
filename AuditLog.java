
import java.util.Arrays;

public class AuditLog {

    public static int findOrInsertionSlot(
            long[] timestamps,
            int fromIndex,
            int toIndex,
            long targetKey) {

        int result = Arrays.binarySearch(
                timestamps, fromIndex, toIndex, targetKey);

        if (result >= 0) {
            return result;
        }

        return -result - 1;
    }

    public static void main(String[] args) {

        long[] timestamps = {100, 200, 300, 400, 500, 600};
        int result1 = findOrInsertionSlot(timestamps, 1, 5, 300);
        int result2 = findOrInsertionSlot(timestamps, 1, 5, 350);
        System.out.println("Found index: " + result1);
        System.out.println("Insertion index: " + result2);
    }
}
