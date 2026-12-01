package streams;

import java.util.List;

// Verification for the fixed StatementService (provided by the agent).
// Write predictions for (A)-(C) BEFORE running.
public class StatementCheck {
    public static void main(String[] args) {
        List<StatementService.Transaction> txs = List.of(
                new StatementService.Transaction("001", "DEPOSIT", 5_000_000),
                new StatementService.Transaction("001", "WITHDRAW", 2_000_000),
                new StatementService.Transaction("002", "WITHDRAW", 15_000_000),
                new StatementService.Transaction("001", "WITHDRAW", 3_000_000));

        StatementService service = new StatementService();

        // Simulates an account number read from an HTTP request: a NEW String object
        String fromRequest = new String("001");

        System.out.println("(A) " + service.transactionsOf(txs, fromRequest).size());
        System.out.println("(B) " + service.totalWithdrawn(txs));
        System.out.println("(C) " + service.hasLargeWithdrawal(txs));
    }
}

// Predictions (write before running):
// (A) 3
// (B) 20_000_000
// (C) true
