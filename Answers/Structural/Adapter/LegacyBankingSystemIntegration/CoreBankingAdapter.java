import java.math.BigDecimal;

public class CoreBankingAdapter implements BankingService {
    private final CoreBankingSystem legacySystem;

    // Depend on abstraction via composition
    public CoreBankingAdapter(CoreBankingSystem legacySystem) {
        this.legacySystem = legacySystem;
    }

    @Override
    public AccountDetails getAccount(String accountNumber) {
        try {
            long legacyAccNo = parseAccountNumber(accountNumber);
            AccountRecord record = legacySystem.fetchAccount(legacyAccNo);

            String operationalStatus = record.isFrozen() ? "BLOCKED" : "ACTIVE";
            return new AccountDetails(accountNumber, operationalStatus, record.customerFullName());
        } catch (Exception e) {
            System.err.println("[Adapter Exception Handled] " + e.getMessage());
            return new AccountDetails(accountNumber, "UNKNOWN_ERROR", "N/A");
        }
    }

    @Override
    public TransactionResult transfer(String from, String to, double amount) {
        try {
            long src = parseAccountNumber(from);
            long dest = parseAccountNumber(to);
            BigDecimal value = BigDecimal.valueOf(amount);

            int legacyStatusCode = legacySystem.moveMoney(src, dest, value);

            // Map legacy integer flags to clear domain Enums
            return switch (legacyStatusCode) {
                case 0 -> TransactionResult.SUCCESS;
                case 1 -> TransactionResult.INSUFFICIENT_BALANCE;
                case 2 -> TransactionResult.ACCOUNT_BLOCKED;
                default -> TransactionResult.UNKNOWN_ERROR;
            };
        } catch (Exception e) {
            System.err.println("[Adapter Exception Handled] Transfer operation failed: " + e.getMessage());
            return TransactionResult.UNKNOWN_ERROR;
        }
    }

    @Override
    public Balance getBalance(String accountNumber) {
        try {
            long legacyAccNo = parseAccountNumber(accountNumber);
            double cashValue = legacySystem.availableBalance(legacyAccNo);
            return new Balance(accountNumber, cashValue);
        } catch (Exception e) {
            System.err.println("[Adapter Exception Handled] Balance fetch failed: " + e.getMessage());
            return new Balance(accountNumber, 0.0);
        }
    }

    // Centralized safe conversion helper
    private long parseAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.strip().isEmpty()) {
            throw new IllegalArgumentException("Invalid Input: Account identifier string is blank.");
        }
        try {
            return Long.parseLong(accountNumber);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Data Error: Formatter cannot parse alpha string token directly to long.");
        }
    }
}