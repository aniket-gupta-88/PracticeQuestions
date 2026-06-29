public class RazorpayPayment implements Payment {
    @Override public void authorize() { System.out.println("[Razorpay] Verifying API handshake..."); }
    @Override public void pay(double amount) { System.out.println("[Razorpay] Routing checkout for ₹" + amount); }
    @Override public void refund(String txId) { System.out.println("[Razorpay] Crediting customer wallet from reference: " + txId); }
    @Override public void checkStatus(String txId) { System.out.println("[Razorpay] Querying API Engine for: " + txId); }
}