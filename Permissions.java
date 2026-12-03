
public class Permissions {

    static final int ENTER = 1;
    static final int LOCK = 2;
    static final int GUEST = 4;
    static final int FREEZE = 8;

    static int grant(int current, int flag) {
        return current | flag;
    }

    static int revoke(int current, int flag) {
        return current & ~flag;
    }

    static boolean has(int current, int flag) {
        return (current & flag) != 0;
    }

    static int toggle(int current, int flag) {
        return current ^ flag;
    }

    static String describe(int current) {

        String result = "";

        result += has(current, ENTER) ? "ENTER|" : "";
        result += has(current, LOCK) ? "LOCK|" : "";
        result += has(current, GUEST) ? "GUEST|" : "";
        result += has(current, FREEZE) ? "FREEZE|" : "";

        if (result.length() == 0) {
            return "NONE";
        }
        return result.substring(0, result.length() - 1);
    }

    public static void main(String[] args) {

        int current = 0;
        current = grant(current, ENTER);
        System.out.println(describe(current));
        current = grant(current, GUEST);
        System.out.println(describe(current));
        current = toggle(current, LOCK);
        System.out.println(describe(current));
        current = revoke(current, ENTER);
        System.out.println(describe(current));
    }
}
