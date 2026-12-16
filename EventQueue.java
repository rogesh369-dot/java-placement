
import java.util.Arrays;

class Event {

    String name;
    Event(String name) {
        this.name = name;
    }
}

public class EventQueue {
    public static Event[] growQueue(Event[] current, int newCapacity) {
        if (newCapacity < current.length) {
            throw new IllegalArgumentException("New capacity cannot be smaller");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {
        Event[] current = {
            new Event("Login"),
            new Event("Payment"),
            new Event("Logout")
        };

        Event[] expanded = growQueue(current, 6);
        System.out.println("Expanded Queue:");

        for (int i = 0; i < expanded.length; i++) {
            if (expanded[i] != null) {
                System.out.println(i + ": " + expanded[i].name);
            } else {
                System.out.println(i + ": null");
            }
        }
    }
}
