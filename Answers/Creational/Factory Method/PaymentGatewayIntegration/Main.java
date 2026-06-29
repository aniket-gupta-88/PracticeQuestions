// Future Requirement Class (PhonePe Integration example)
class PhonePePayment implements Payment {
    @Override public void authorize() { System.out.println("[PhonePe] Triggering UPI context verification..."); }
    @Override public void pay(double amount) { System.out.println("[PhonePe] Collecting payment via VPA channel for ₹" + amount); }
    @Override public void refund(String txId) { System.out.println("[PhonePe] Initiating immediate UPI reversal on: " + txId); }
    @Override public void checkStatus(String txId) { System.out.println("[PhonePe] Inspecting NPCI clearing status for: " + txId); }
}

public class Main {
    public static void main(String[] args) {
        // 1. Process Standard Supported Providers
        try {
            Payment checkoutChannel = PaymentFactory.create("STRIPE", 2500.50);
            checkoutChannel.authorize();
            checkoutChannel.pay(2500.50);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        // 2. Validate Defensive Validation Handlers (Negative Bounds Testing)
        try {
            PaymentFactory.create("RAZORPAY", -100.00);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught Expected Error: " + e.getMessage());
        }

        // 3. Dynamic Expansion Validation (Adding PhonePe seamlessly at runtime)
        System.out.println("\n--- Injecting PhonePe Ecosystem Dynamically ---");
        PaymentFactory.registerProvider("PHONEPE", PhonePePayment::new);

        // Fetch and process via newly added provider without changing internal factory logic
        Payment phonePeSession = PaymentFactory.create("PHONEPE", 450.00);
        phonePeSession.authorize();
        phonePeSession.pay(450.00);
    }
}