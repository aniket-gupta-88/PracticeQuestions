public class PinVerifiedState implements ATMState {
    private final ATM atm;

    public PinVerifiedState(ATM atm) { this.atm = atm; }

    @Override public void insertCard() { System.out.println("❌ Error: Ingestion blocked."); }

    @Override
    public void withdraw(double amount) {
        int withdrawalAmount = (int) amount;
        if (withdrawalAmount > atm.getCashBalance()) {
            System.out.println("🛑 [Cash Vault] Transaction Denied: Terminal inventory insufficient.");
            ejectCard();
        } else {
            System.out.println("💵 [Vault Dispenser] Dispensing cash value: ₹" + withdrawalAmount);
            atm.deductCash(withdrawalAmount);

            if (atm.getCashBalance() <= 0) {
                System.out.println("⚠️ [Hardware Alert] Terminal inventory exhausted completely.");
                atm.setState(atm.getOutOfServiceState());
            } else {
                ejectCard();
            }
        }
    }

    @Override
    public void ejectCard() {
        System.out.println("↩️ [Hardware Motor] Session closed. Card pushed out of drive block slot.");
        atm.setState(atm.getIdleState());
    }

    @Override public void enterPin(int pin) { System.out.println("❌ Error: Identity verified already."); }
    @Override public void selectTransaction(String tx) { System.out.println("💼 Menu Selected: " + tx); }
    @Override public void refillCash(int amt) { System.out.println("❌ Error: Forbidden operational mode step."); }
}