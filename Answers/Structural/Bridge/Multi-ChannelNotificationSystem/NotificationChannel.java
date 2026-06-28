// NotificationChannel.java (Implementation Interface)
public interface NotificationChannel {
    void sendRawMessage(String title, String message);
}

// EmailChannel.java (Concrete Implementation)
//public
class EmailChannel implements NotificationChannel {
    @Override
    public void sendRawMessage(String title, String message) {
        System.out.println(" -> [SMTP Server] Dispatching Email. Subject: [" + title + "] Content: " + message);
    }
}

// SMSChannel.java (Concrete Implementation)
//public
class SMSChannel implements NotificationChannel {
    @Override
    public void sendRawMessage(String title, String message) {
        System.out.println(" -> [SMS Gateway] Emitting cellular text wire packet. [" + title + "]: " + message);
    }
}

// SlackChannel.java (Concrete Implementation)
//public
class SlackChannel implements NotificationChannel {
    @Override
    public void sendRawMessage(String title, String message) {
        System.out.println(" -> [Slack Webhook] Posting markdown rich card to channel. " + title + " - " + message);
    }
}