public abstract class NotificationDecorator implements Notification {
    protected final Notification wrappedNotification;

    public NotificationDecorator(Notification notification){
        this.wrappedNotification = notification;
    }

    @Override
    public void send(String message){
        wrappedNotification.send(message);
    }
}