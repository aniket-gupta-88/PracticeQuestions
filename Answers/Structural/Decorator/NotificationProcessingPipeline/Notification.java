public interface Notification {
    void send(String message);
}

//public
class EmailNotification implements Notification {
    @Override
    public void send(String message){
        System.out.println(" => [Email Client] Sending final email payload: " + message);
    }
}

//public
class SMSNotification implements Notification{
    @Override
    public void send(String message){
        System.out.println(" => [SMS Gateway] Routing final text wire-packet: " + message);
    }
}