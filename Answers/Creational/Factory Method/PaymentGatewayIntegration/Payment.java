public interface Payment {
    void authorize();
    void pay(double amount);
    void refund(String transactionId);
    void checkStatus(String transactionId);
}