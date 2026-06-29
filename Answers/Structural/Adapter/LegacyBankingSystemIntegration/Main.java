public class Main {
    public static void main(String[] args) {
        // Instantiate the system utilizing the Adapter design pipeline
        CoreBankingSystem cbsBackend = new CoreBankingSystem();
        BankingService modernBankAPI = new CoreBankingAdapter(cbsBackend);

        System.out.println("--- Bootstrapping Modern Adapter API Client Context ---");

        // 1. Verify standard translation pipelines
        AccountDetails details = modernBankAPI.getAccount("12345678");
        System.out.println("Account Target: " + details.holderName() + " | Status: " + details.status());

        Balance balance = modernBankAPI.getBalance("12345678");
        System.out.println("Current Account Balance: $" + balance.amount());

        // 2. Test status code structural transformations
        TransactionResult successTx = modernBankAPI.transfer("1001", "1002", 500.00);
        System.out.println("Transaction Status 1 (Normal): " + successTx);

        TransactionResult failTx = modernBankAPI.transfer("999", "1002", 500.00);
        System.out.println("Transaction Status 2 (Simulated Low Funds): " + failTx);

        // 3. Test defensive failure handlers against malformed inputs
        System.out.println("\n--- Testing Defensive Validation Handlers ---");
        TransactionResult badRoute = modernBankAPI.transfer("INVALID_ACC_STR", "1002", 50.00);
        System.out.println("Result for malformed input parsing rejection: " + badRoute);
    }
}