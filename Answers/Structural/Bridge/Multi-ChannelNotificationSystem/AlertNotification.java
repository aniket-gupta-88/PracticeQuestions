// AlertNotification.java (Refined Abstraction)
public class AlertNotification extends Notification {
    public AlertNotification(NotificationChannel channel) { super(channel); }

    @Override
    public void send(String message) {
        // Business logic layer: Prefixes standard priority tag headers
        channel.sendRawMessage("ALERT / LOW PRIORITY", message);
    }
}