public interface ATMState {
    void insertCard();
    void ejectCard();
    void enterPin(int pin);
    void selectTransaction(String transactionType);
    void withdraw(double amount);
    void refillCash(int amount);
}