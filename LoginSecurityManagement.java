
class User {
    static int maxAttempts;
    static {
        maxAttempts = 3;
        System.out.println("Login Security Policy Loaded!");
        System.out.println("Maximum Login Attempts: " + maxAttempts);
        System.out.println("--------------------------------");
    }
    String username;
    String password;
    int attempts;
    boolean locked;

    User(String username, String password) {
        this.username = username;
        this.password = password;
        this.attempts = 0;
        this.locked = false;
    }

    static boolean isEligible(User u) {
        return u.attempts < maxAttempts && !u.locked;
    }

    void login(String enteredPassword) {

        System.out.println("\nLogin attempt for: " + username);

        if (!isEligible(this)) {
            locked = true;
            System.out.println("Account is locked!");
            return;
        }

        if (password.equals(enteredPassword)) {
            System.out.println("Login successful!");
            attempts = 0;
        } else {
            attempts++;

            System.out.println("Incorrect password!");
            System.out.println("Attempts used: " + attempts);

            if (attempts >= maxAttempts) {
                locked = true;
                System.out.println("Account locked due to maximum attempts!");
            } else {
                System.out.println("Remaining attempts: " + (maxAttempts - attempts));
            }
        }
    }

    void display() {
        System.out.println("\nUsername: " + username);
        System.out.println("Login Attempts: " + attempts);
        System.out.println("Account Status: " + (locked ? "Locked" : "Active"));
        System.out.println("----------------------------");
    }
}

public class LoginSecurityManagement {
    public static void main(String[] args) {
        User u1 = new User("Arun", "1234");
        User u2 = new User("Bala", "5678");
        User u3 = new User("Kumar", "abcd");
        System.out.println("\nLOGIN SECURITY MANAGEMENT");
        System.out.println("==========================");
        u1.login("1234");
        u2.login("0000");
        u2.login("5678");
        u3.login("1111");
        u3.login("2222");
        u3.login("3333");
        u3.login("abcd");
        System.out.println("\nFINAL USER ACCOUNT DETAILS");
        u1.display();
        u2.display();
        u3.display();
        System.out.println("LOGIN ELIGIBILITY CHECK");
        System.out.println("Arun: " + User.isEligible(u1));
        System.out.println("Bala: " + User.isEligible(u2));
        System.out.println("Kumar: " + User.isEligible(u3));
    }
}
