interface Notification {
    void send();
}

// Real implementation
class EmailNotification implements Notification {
    @Override
    public void send() {
        System.out.println("Sending Email...");
    }
}

// Null Object
class NoNotification implements Notification {
    @Override
    public void send() {
        // Do nothing
        System.out.println("Null object...");
    }
}

public class NullObjectPattern {
    public static void main(String[] args) {

        Notification notification;

        boolean sendNotification = false;

        if (sendNotification) {
            notification = new EmailNotification();
        } else {
            notification = new NoNotification();
        }

        // No null check required
        notification.send();
    }
}