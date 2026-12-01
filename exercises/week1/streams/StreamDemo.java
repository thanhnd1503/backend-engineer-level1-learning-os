package streams;

import java.util.ArrayList;
import java.util.List;

// Part 2 (read and predict): code provided by the agent.
// Write your predictions for parts (1)-(6) and question (Q) BEFORE compiling/running.
public class StreamDemo {

        record Transaction(String accountNumber, long amount) {
        }

        public static void main(String[] args) {
                List<Transaction> txs = List.of(
                                new Transaction("001", 500),
                                new Transaction("002", 2000),
                                new Transaction("001", 1500),
                                new Transaction("003", 150),
                                new Transaction("002", 3000));

                System.out.println("--- (1) accounts with a transaction > 1000");
                List<String> accounts = txs.stream()
                                .filter(t -> t.amount() > 1000)
                                .map(t -> t.accountNumber())
                                .toList();
                System.out.println(accounts);

                System.out.println("--- (2) number of transactions of account 002");
                long n = txs.stream()
                                .filter(t -> t.accountNumber().equals("002"))
                                .count();
                System.out.println(n);

                System.out.println("--- (3) total amount of account 001");
                long total001 = txs.stream()
                                .filter(t -> t.accountNumber().equals("001"))
                                .mapToLong(t -> t.amount())
                                .sum();
                System.out.println(total001);

                System.out.println("--- (4) anyMatch");
                System.out.println(txs.stream().anyMatch(t -> t.amount() > 5000));
                System.out.println(txs.stream().anyMatch(t -> t.accountNumber().equals("003")));

                System.out.println("--- (5) source list after all streams");
                System.out.println(txs.size());

                System.out.println("--- (6) forEach that adds to an outside list");
                List<Long> small = new ArrayList<>();
                txs.stream()
                                .filter(t -> t.amount() < 1000)
                                .forEach(t -> small.add(t.amount()));
                System.out.println(small);

                // (Q) If you uncomment the next two lines, does it compile? Why?
                // long count = 0;
                // txs.stream().forEach(t -> count++);
        }
}

// Predictions (write before compiling/running):
// (javac) Does javac print any message? If yes, what kind?
// No
// (1)
// --- (1) accounts with a transaction > 1000
// [002, 001, 002]
// (2)
// --- (2) number of transactions of account 002
// 2
// (3)
// --- (3) total amount of account 001
// 2000
// (4)
// --- (4) anyMatch
// false
// true
// (5)
// --- (5) source list after all streams
// 5
// (6)
// --- (6) forEach that adds to an outside list
// [500, 150]
// (Q)
// If you uncomment the next two lines, does it compile? Why?
// No, it does not compile. The variable 'count' is effectively final in the
// lambda
