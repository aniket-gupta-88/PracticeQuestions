// CriticalNotification.java (Refined Abstraction)
public class CriticalNotification extends Notification {
    public CriticalNotification(NotificationChannel channel) { super(channel); }

    @Override
    public void send(String message) {
        // Business logic layer: Elevates severity markers
        String escalatedContent = message.toUpperCase() + " [IMMEDIATE ATTENTION REQUIRED]";
        channel.sendRawMessage("CRITICAL SEVERITY LEVEL 1", escalatedContent);
    }
}