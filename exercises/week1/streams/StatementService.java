package streams;

import java.util.ArrayList;
import java.util.List;

// Part 3 (review flawed code): written by the agent with planted defects,
// like code an AI assistant might generate. It compiles. Do not run it yet.
//
// Business rules:
// - transactionsOf: return all transactions of one account. The account number
//   comes from the HTTP request (user input), not from a literal in the code.
// - totalWithdrawn: return the total MONEY withdrawn (sum of WITHDRAW amounts).
// - hasLargeWithdrawal: true if any withdrawal is above 10,000,000 VND
//   (used on every request for fraud checks, lists can be long).
public class StatementService {

    record Transaction(String accountNumber, String type, long amount) {
    }

    public List<Transaction> transactionsOf(List<Transaction> all, String accountNumber) {
        return all.stream()
                .filter(t -> t.accountNumber().equals(
                        accountNumber))
                .toList();
    }

    public long totalWithdrawn(List<Transaction> txs) {
        return txs.stream()
                .filter(t -> t.type().equals("WITHDRAW"))
                .mapToLong(t -> t.amount())
                .sum();
    }

    public boolean hasLargeWithdrawal(List<Transaction> txs) {
        return txs.stream()
                .filter(t -> t.type().equals("WITHDRAW") && t.amount() > 10_000_000L)
                .anyMatch(t -> true);
    }
}

// Review notes (write here):
// For each defect: line, type (correctness / performance / maintainability),
// what goes wrong, and the fix idea.
// Defect 1: .forEach(t -> result.add(t))
// - Issue: Inefficient use of forEach for collecting results.
// Defect 2: .map(t -> t.amount())
// - Issue: Using map() followed by count() is incorrect for summing amounts. It
// should use mapToLong() and sum() instead of count() to get the total
// withdrawn amount.
// Defect 3: t.amount() > 10_000_000
// - Issue: 10_000_000 seem like not a number, but a string. It should be
// 10_000_000L to indicate a long literal.
// Defect 4: .count() > 0
// - Issue: Use anyMatch() instead of count() for better performance and
// readability.