

import java.util.Arrays;
import java.util.List;

public class ShiftRoster {

    public static List<String> resetShiftRoster(
            String[] roster, String defaultRole) {

        Arrays.fill(roster, defaultRole);
        return Arrays.asList(roster);
    }

    public static void main(String[] args) {

        String[] roster = {"MANAGER", "WORKER", "SUPERVISOR"};
        List<String> shiftList = resetShiftRoster(roster, "OPEN");
        System.out.println("After Reset:");
        System.out.println(shiftList);
        shiftList.set(1, "WORKER");
        System.out.println("After List Modification:");
        System.out.println("List: " + shiftList);
        System.out.println("Array: " + Arrays.toString(roster));
        try {
            shiftList.add("MANAGER");
        } catch (UnsupportedOperationException e) {
            System.out.println("Add operation is not allowed");
        }
    }
}
