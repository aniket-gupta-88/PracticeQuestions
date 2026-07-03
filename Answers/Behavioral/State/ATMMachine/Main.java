public class Main {
    public static void main(String[] args) {
        System.out.println("--- Initializing ATM Station Context Configuration ---");
        ATM bankTerminal = new ATM(5000); // Terminal initialized with ₹5,000 total inventory

        System.out.println("\n--- Scenario A: Valid Operational Flow Execution ---");
        bankTerminal.insertCard();
        bankTerminal.enterPin(1234);
        bankTerminal.selectTransaction("CASH_WITHDRAWAL");
        bankTerminal.withdraw(2000);

        System.out.println("\n--- Scenario B: Edge-Case Invalid Actions Rejection ---");
        // Attempting to withdraw cash immediately without completing previous prerequisite sequences
        bankTerminal.withdraw(1000);

        System.out.println("\n--- Scenario C: Empty Balance Out-Of-Service System Recovery ---");
        bankTerminal.insertCard();
        bankTerminal.enterPin(1234);
        // Withdraw the remaining ₹3,000 to empty the vault entirely
        bankTerminal.withdraw(3000);

        // Attempt to interact with the exhausted terminal
        System.out.println("\n[Action] Attempting interaction with dead terminal...");
        bankTerminal.insertCard();

        // System Recovery Admin Refill Flow
        System.out.println("\n[Admin Action] Replenishing system cash inventory vaults...");
        bankTerminal.refillCash(10000);
    }
}