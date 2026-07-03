public class OutOfServiceState implements ATMState {
    private final ATM atm;

    public OutOfServiceState(ATM atm) { this.atm = atm; }

    @Override
    public void refillCash(int amount) {
        atm.addCash(amount);
        System.out.println("🛠️ [Admin Service] Loaded cash vault. New Balance: ₹" + atm.getCashBalance());
        atm.setState(atm.getIdleState());
    }

    @Override public void insertCard() { System.out.println("🛑 Terminal Offline: Out of service. Operations suspended."); }
    @Override public void ejectCard() { System.out.println("🛑 Terminal Offline."); }
    @Override public void enterPin(int pin) { System.out.println("🛑 Terminal Offline."); }
    @Override public void selectTransaction(String tx) { System.out.println("🛑 Terminal Offline."); }
    @Override public void withdraw(double amt) { System.out.println("🛑 Terminal Offline."); }
}
