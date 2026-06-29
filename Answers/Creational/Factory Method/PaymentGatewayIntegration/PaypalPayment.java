public class PaypalPayment implements Payment {
    @Override public void authorize() { System.out.println("[PayPal] Checking express user session..."); }
    @Override public void pay(double amount) { System.out.println("[PayPal] Charging linked account for ₹" + amount); }
    @Override public void refund(String txId) { System.out.println("[PayPal] Initiating deep currency refund on: " + txId); }
    @Override public void checkStatus(String txId) { System.out.println("[PayPal] Verifying secure IPN response for: " + txId); }
}