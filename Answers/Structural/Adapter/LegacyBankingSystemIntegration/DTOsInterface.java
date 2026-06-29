public class DTOsInterface {}

//public
record AccountDetails(String accountNumber, String status, String holderName) {}

//public
record Balance(String accountNumber, double amount) {}

//public
enum TransactionResult {
    SUCCESS,
    INSUFFICIENT_BALANCE,
    ACCOUNT_BLOCKED,
    UNKNOWN_ERROR
}

//public
interface BankingService {
    AccountDetails getAccount(String accountNumber);
    TransactionResult transfer(String from , String to, double amount);
    Balance getBalance(String accountNumber);
}