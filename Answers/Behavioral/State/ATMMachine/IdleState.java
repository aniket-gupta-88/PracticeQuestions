public class IdleState implements ATMState {
    private final ATM atm;

    public IdleState(ATM atm) { this.atm = atm; }

    @Override
    public void insertCard() {
        System.out.println("💳 [Card Sensor] Card captured successfully. Authenticate session.");
        atm.setState(atm.getCardInsertedState());
    }

    @Override public void ejectCard() { System.out.println("❌ Error: No active card located inside container vault."); }
    @Override public void enterPin(int pin) { System.out.println("❌ Error: Insert debit chip token prior to entry."); }
    @Override public void selectTransaction(String tx) { System.out.println("❌ Error: Action locked. Authenticate first."); }
    @Override public void withdraw(double amt) { System.out.println("❌ Error: Request rejected. Unauthorized step."); }
    @Override public void refillCash(int amt) { System.out.println("❌ Error: Operations locked. Terminal must be out of service."); }
}