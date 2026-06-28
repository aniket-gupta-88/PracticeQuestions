// OTPNotification.java (Refined Abstraction)
public class OTPNotification extends Notification {
    public OTPNotification(NotificationChannel channel) { super(channel); }

    @Override
    public void send(String message) {
        channel.sendRawMessage("SECURITY: ONE-TIME PASSCODE", "Your secure verification identifier is: " + message);
    }
}