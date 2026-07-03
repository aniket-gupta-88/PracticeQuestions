public class CardInsertedState implements ATMState {
    private final ATM atm;

    public CardInsertedState(ATM atm) { this.atm = atm; }

    @Override public void insertCard() { System.out.println("❌ Error: Dual ingestion blocked. Slot busy."); }

    @Override
    public void enterPin(int pin) {
        if (pin == 1234) { // Mock validation pass logic criteria
            System.out.println("✅ [SecOps] PIN identity verified successfully. Selection menus active.");
            atm.setState(atm.getPinVerifiedState());
        } else {
            System.out.println("🛑 [SecOps] Incorrect PIN identifier entered.");
            ejectCard();
        }
    }

    @Override
    public void ejectCard() {
        System.out.println("↩️ [Hardware Motor] Returning card out of user slot.");
        atm.setState(atm.getIdleState());
    }

    @Override public void selectTransaction(String tx) { System.out.println("❌ Error: Access denied. Submit code pin credentials."); }
    @Override public void withdraw(double amt) { System.out.println("❌ Error: Transaction locked until code pin is matching."); }
    @Override public void refillCash(int amt) { System.out.println("❌ Error: Action rejected."); }
}