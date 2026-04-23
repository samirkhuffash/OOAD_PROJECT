// Part of Observer Pattern: Notification acts as a message sent to observers
public class Notification {
    private String message;
    private String recipient;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public void send() {
        System.out.println("[NOTIFICATION to " + recipient + "]: " + message);
    }
}
