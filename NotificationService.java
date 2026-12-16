
import java.util.ArrayList;

class Notification {
    String recipient;
    String message;
    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    Notification(Notification n) {
        this.recipient = n.recipient;
        this.message = n.message;
    }

    void send() {
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String recipient, String message, String subject, boolean attachment) {

        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }

    EmailNotification(EmailNotification e) {
        super(e);
        this.subject = e.subject;
        this.attachment = e.attachment;
    }

    @Override
    void send() {
        System.out.println("\n--- Email Notification ---");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;

    SMSNotification(String recipient, String message, String phoneNumber, int characterLimit) {

        super(recipient, message);
        this.phoneNumber = phoneNumber;
        this.characterLimit = characterLimit;
    }

    SMSNotification(SMSNotification s) {
        super(s);

        this.phoneNumber = s.phoneNumber;
        this.characterLimit = s.characterLimit;
    }

    @Override
    void send() {
        System.out.println("\n--- SMS Notification ---");
        String smsMessage = message;
        if (smsMessage.length() > characterLimit) {
            smsMessage = smsMessage.substring(0, characterLimit);
        }

        System.out.println("Recipient: " + recipient);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Message: " + smsMessage);
        System.out.println("Character Limit: " + characterLimit);
    }
}

class PushNotification extends Notification {
    String deviceID;
    String priority;

    PushNotification(String recipient, String message, String deviceID, String priority) {
        super(recipient, message);
        this.deviceID = deviceID;
        this.priority = priority;
    }

    PushNotification(PushNotification p) {
        super(p);
        this.deviceID = p.deviceID;
        this.priority = p.priority;
    }

    @Override
    void send() {
        System.out.println("\n--- Push Notification ---");
        super.send();
        System.out.println("Device ID: " + deviceID);
        System.out.println("Priority: " + priority);
    }
}

// Main class
public class NotificationService {
    public static void main(String[] args) {
        EmailNotification email = new EmailNotification(
            "Arun",
            "Your order has been successfully delivered. Thank you!",
            "Order Delivery",
            true
        );

        SMSNotification sms = new SMSNotification(
            "Arun",
            "Your order has been successfully delivered. Thank you!",
            "9876543210",
            30
        );

        PushNotification push = new PushNotification(
            "Arun",
            "Your order has been successfully delivered. Thank you!",
            "DEVICE123",
            "High"
        );

        ArrayList<Notification> notifications = new ArrayList<>();
        notifications.add(email);
        notifications.add(sms);
        notifications.add(push);
        System.out.println("===== ORIGINAL NOTIFICATIONS =====");
        for (Notification n : notifications) {
            n.send();
        }

        System.out.println("\n===== COPIED NOTIFICATIONS =====");
        EmailNotification emailCopy = new EmailNotification(email);
        SMSNotification smsCopy = new SMSNotification(sms);
        PushNotification pushCopy = new PushNotification(push);
        emailCopy.send();
        smsCopy.send();
        pushCopy.send();
    }
}

