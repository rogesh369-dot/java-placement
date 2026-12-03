public class Billing {

    static long toPaise(String rupees) {

        String[] parts = rupees.split("\\\\.");
        long whole = Long.parseLong(parts[0]);
        long fraction = (parts.length > 1) ? Long.parseLong((parts[1] + "00").substring(0, 2)) : 0;
        return whole * 100 + fraction;

    }

    static long applyDiscount(long paise, int percent) {
        return (paise * (100 - percent) + 50) / 100;
    }

    static long addGst(long paise, int rate) {
        return (paise * (100 + rate) + 50) / 100;
    }

    static String format(long paise) {
        return "Rs. " + (paise / 100) + "." + String.format("%02d", paise % 100);
    }

    public static void main(String[] args) {
        long a = toPaise("0.10");
        long b = toPaise("0.20");
        System.out.println("0.1 + 0.2 = " + format(a + b));
        long item1 = toPaise("199.99");
        long item2 = toPaise("250.50");
        long item3 = toPaise("100.00");
        long subtotal = item1 + item2 + item3;
        long discounted = applyDiscount(subtotal, 12);
        long total = addGst(discounted, 18);
        System.out.println("Subtotal: " + format(subtotal));
        System.out.println("After 12% discount: " + format(discounted));
        System.out.println("After 18% GST: " + format(total));

    }

}