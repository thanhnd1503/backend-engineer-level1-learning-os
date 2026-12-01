package gate;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class StatementService {
    public List<Transaction> load(FakeFileReader reader) {
        try (reader) {
            List<String> lines = reader.readLines();
            List<Transaction> transactions = new ArrayList<>();
            for (String line : lines) {
                String[] parts = line.split(",");
                if (parts.length != 3) {
                    throw new IllegalArgumentException("Invalid line format: " + line);
                }
                String accountNumber = parts[0].trim();
                String type = parts[1].trim();
                long amount = Long.parseLong(parts[2].trim());
                transactions.add(new Transaction(accountNumber, type, amount));
            }
            return transactions;
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read transactions", e);
        }
    }

    public List<Transaction> transactionsOf(List<Transaction> all, String accountNumber) {
        return all.stream()
                .filter(transaction -> transaction.accountNumber().equals(accountNumber))
                .toList();
    }

    public long totalWithdrawn(List<Transaction> txs, String accountNumber) {
        return txs.stream()
                .filter(transaction -> transaction.accountNumber().equals(accountNumber)
                        && transaction.type().equals("WITHDRAW"))
                .mapToLong(transaction -> transaction.amount())
                .sum();
    }

    public List<String> suspiciousAccounts(List<Transaction> txs) {
        return txs.stream()
                .filter(transaction -> transaction.type().equals("WITHDRAW") && transaction.amount() > 10_000_000L)
                .map(transaction -> transaction.accountNumber())
                .distinct()
                .toList();
    }

    public Result<Long> balanceOf(Map<String, Long> balances, String accountNumber) {
        if (balances.containsKey(accountNumber)) {
            return new Result<>(true, balances.get(accountNumber), null);
        }
        return new Result<>(false, null, "Account not found: " + accountNumber);
    }
}
