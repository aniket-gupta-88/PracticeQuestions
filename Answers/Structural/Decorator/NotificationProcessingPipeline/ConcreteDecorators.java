public class ConcreteDecorators {}

//public
class EncryptionDecorator extends NotificationDecorator {
    public EncryptionDecorator(Notification notification) { super(notification); }

    @Override
    public void send(String message){
        String encrypted ="[Encrypted ( " + message + ")]";
        System.out.println("[Layer: Encryption] Scrambling clear text payload into Cipher text.");
        super.send(encrypted);
    }
}

// CompressionDecorator.java
//public
class CompressionDecorator extends NotificationDecorator {
    public CompressionDecorator(Notification notification) { super(notification); }

    @Override
    public void send(String message) {
        String compressed = "[Compressed(" + message + ")]";
        System.out.println("[Layer: Compression] Deflating text footprint size.");
        super.send(compressed);
    }
}

// RetryDecorator.java
//public
class RetryDecorator extends NotificationDecorator {
    public RetryDecorator(Notification notification) { super(notification); }

    @Override
    public void send(String message) {
        int maxRetries = 3;
        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                System.out.println("[Layer: Retry] Attempting delivery execution step (" + attempt + ")...");
                // Attempt execution downstream
                super.send(message);
                break; // Exit loop on clean execution delivery
            } catch (Exception e) {
                if (attempt == maxRetries) throw e;
                System.out.println("[Layer: Retry] Failed. Retrying network socket pool connection...");
            }
        }
    }
}

// LoggingDecorator.java
//public
class LoggingDecorator extends NotificationDecorator {
    public LoggingDecorator(Notification notification) { super(notification); }

    @Override
    public void send(String message) {
        System.out.println("[Layer: Logging] Staging execution telemetry. Outbound trace initialized.");
        super.send(message);
        System.out.println("[Layer: Logging] Complete. Outbound packet successfully processed.");
    }
}
