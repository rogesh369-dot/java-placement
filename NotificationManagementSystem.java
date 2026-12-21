
class Notification {

    protected void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}

class EmailNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}

class SMSNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

class PushNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

public class NotificationManagementSystem {
    static void sendMessage(Notification notification, String message) {
        notification.sendNotification(message);
    }

    public static void main(String[] args) {

        EmailNotification email = new EmailNotification();
        SMSNotification sms = new SMSNotification();
        PushNotification push = new PushNotification();
        System.out.println("NOTIFICATION SYSTEM");
        System.out.println("-------------------");
        sendMessage(email, "Welcome to the organization!");
        sendMessage(sms, "Your OTP is 123456.");
        sendMessage(push, "You have a new update.");
    }
}
