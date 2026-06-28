public class Main {
    public static void main(String[] args) {
        System.out.println("--- Dynamic Component Assembly via Bridge Wire ---");

        // 1. Pair a standard low-priority Alert with an Email channel
        Notification systemAlert = new AlertNotification(new EmailChannel());
        systemAlert.send("Disk utilization index has reached 78%.");

        // 2. Pair a Critical notification with a Slack channel instantly without class changes
        Notification databaseCrashAlert = new CriticalNotification(new SlackChannel());
        databaseCrashAlert.send("Database connection pool dropped to 0. Mainframe unreachable.");

        // 3. Pair a Security OTP token with an SMS channel
        Notification loginToken = new OTPNotification(new SMSChannel());
        loginToken.send("482-910");

        System.out.println("\n[Verification] Abstraction and Implementation axes successfully decoupled.");
    }
}