public class Booking {

    private final String guestName;
    private final int roomNumber;
    private final String[] services;

 

    Booking(String guestName, int roomNumber, String[] services) {
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.services = Arrays.copyOf(services, services.length);

    }

    Booking(Booking other) {
        this(other.guestName, other.roomNumber, other.services);
    }

    public String[] getServices() {
        return Arrays.copyOf(services, services.length);
    }

    public void display() {

        System.out.println(guestName + ", room " + roomNumber   + ", services=" + Arrays.toString(services));

    }

    public static void main(String[] args) {
        String[] input = {"Spa", "Breakfast"};
        Booking b = new Booking("Meena", 205, input);
        input[0] = "Changed from input";
        String[] returned = b.getServices();
        returned[1] = "Changed from getter";
        b.display();
        Booking copy = new Booking(b);
        copy.display();

    }

}

