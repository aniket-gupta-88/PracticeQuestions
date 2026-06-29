public class StripePayment implements Payment {
    @Override public void authorize() { System.out.println("[Stripe] Securing authorization token..."); }
    @Override public void pay(double amount) { System.out.println("[Stripe] Debiting ₹" + amount + " via Stripe infrastructure."); }
    @Override public void refund(String txId) { System.out.println("[Stripe] Rolling back transaction: " + txId); }
    @Override public void checkStatus(String txId) { System.out.println("[Stripe] Polling ledger status for: " + txId); }
}