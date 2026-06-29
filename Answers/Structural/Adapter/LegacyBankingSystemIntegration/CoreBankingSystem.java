import java.math.BigDecimal;

record AccountRecord(long accNo, boolean isFrozen, String customerFullName) {}

public class CoreBankingSystem {
    public AccountRecord fetchAccount(long accNo) {
        if (accNo <= 0) throw new IllegalArgumentException("CBS Fatal: Account number out of bounds.");
        return new AccountRecord(accNo, false, "John Doe");
    }

    public int moveMoney(long src, long dest, BigDecimal amount) {
        if (src == 999) return 1; // Simulate Insufficient Balance
        if (src == 888) return 2; // Simulate Blocked Account
        return 0; // Success
    }

    public double availableBalance(long accNo) {
        return 50000.75;
    }
}