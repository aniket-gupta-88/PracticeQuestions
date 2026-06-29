public class Main {
    public static void main(String[] args) {
        System.out.println("--- Scenario A: Complex Nested Pipeline Configuration ---");

        // Build a highly customized pipeline: Logging -> Retry -> Encryption -> Compression -> Email
        Notification pipeline = new LoggingDecorator(
                new RetryDecorator(
                        new EncryptionDecorator(
                                new CompressionDecorator(
                                        new EmailNotification()
                                )
                        )
                )
        );

        // Execute the pipeline from the outermost wrapper down to the core component
        pipeline.send("Secure Transaction Confirmation: $4500.00");

        System.out.println("\n--- Scenario B: Lightweight Alternate Pipeline Configuration ---");

        // Build a separate pipeline setup for another channel dynamically
        Notification smsPipeline = new LoggingDecorator(
                new EncryptionDecorator(
                        new SMSNotification()
                )
        );

        smsPipeline.send("One-Time Passcode: 4891");
    }
}