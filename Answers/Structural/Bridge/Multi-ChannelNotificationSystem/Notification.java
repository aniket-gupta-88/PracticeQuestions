// Notification.java (Abstract Abstraction)
public abstract class Notification {
    // The Bridge: Composition reference to the implementation hierarchy
    protected final NotificationChannel channel;

    protected Notification(NotificationChannel channel) {
        this.channel = channel;
    }

    public abstract void send(String message);
}