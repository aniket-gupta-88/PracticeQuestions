public class ATM {
    private final ATMState idleState;
    private final ATMState cardInsertedState;
    private final ATMState pinVerifiedState;
    private final ATMState outOfServiceState;

    private ATMState currentState;
    private int cashBalance;

    public ATM(int initialCash) {
        this.cashBalance = initialCash;

        // Initialize state singletons pass context reference internally
        this.idleState = new IdleState(this);
        this.cardInsertedState = new CardInsertedState(this);
        this.pinVerifiedState = new PinVerifiedState(this);
        this.outOfServiceState = new OutOfServiceState(this);

        // Establish the initial default system state bootstrap entry point
        if (cashBalance <= 0) {
            this.currentState = outOfServiceState;
        } else {
            this.currentState = idleState;
        }
    }

    // Setters to route runtime transitions safely
    public void setState(ATMState state) {
        if (state != null) {
            System.out.println(String.format("🔄 [ATM Audit] State Transitioning: %s -> %s",
                    this.currentState.getClass().getSimpleName(), state.getClass().getSimpleName()));
            this.currentState = state;
        }
    }

    public void deductCash(int amount) { this.cashBalance -= amount; }
    public void addCash(int amount) { this.cashBalance += amount; }
    public int getCashBalance() { return cashBalance; }

    // State GET hooks
    public ATMState getIdleState() { return idleState; }
    public ATMState getCardInsertedState() { return cardInsertedState; }
    public ATMState getPinVerifiedState() { return pinVerifiedState; }
    public ATMState getOutOfServiceState() { return outOfServiceState; }

    // Context delegation routes map directly onto the active state
    public void insertCard() { currentState.insertCard(); }
    public void ejectCard() { currentState.ejectCard(); }
    public void enterPin(int pin) { currentState.enterPin(pin); }
    public void selectTransaction(String txType) { currentState.selectTransaction(txType); }
    public void withdraw(double amount) { currentState.withdraw(amount); }
    public void refillCash(int amount) { currentState.refillCash(amount); }
}