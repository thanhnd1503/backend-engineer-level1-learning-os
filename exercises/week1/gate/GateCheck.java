package gate;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Provided by the agent. Do not edit. Run after your code compiles.
public class GateCheck {
    private static int passed = 0;
    private static int total = 0;

    private static void check(String name, boolean ok) {
        total++;
        if (ok) {
            passed++;
        }
        System.out.println((ok ? "PASS " : "FAIL ") + name);
    }

    public static void main(String[] args) {
        // --- Account (immutability + exceptions)
        Account acc = new Account("001", 1000);
        Account after = acc.withdraw(300);
        check("01 withdraw returns new balance 700", after.getBalance() == 700);
        check("02 original account still 1000", acc.getBalance() == 1000);

        try {
            acc.withdraw(0);
            check("03 withdraw(0) throws IllegalArgumentException", false);
        } catch (IllegalArgumentException e) {
            check("03 withdraw(0) throws IllegalArgumentException", true);
        }

        try {
            acc.withdraw(5000);
            check("04 withdraw(5000) throws InsufficientFundsException with details", false);
        } catch (InsufficientFundsException e) {
            String m = String.valueOf(e.getMessage());
            check("04 withdraw(5000) throws InsufficientFundsException with details",
                    m.contains("001") && m.contains("1000") && m.contains("5000"));
        }
        check("05 InsufficientFundsException is unchecked",
                RuntimeException.class.isAssignableFrom(InsufficientFundsException.class));

        boolean fieldsFinal = true;
        for (Field f : Account.class.getDeclaredFields()) {
            if (!Modifier.isFinal(f.getModifiers()) || !Modifier.isPrivate(f.getModifiers())) {
                fieldsFinal = false;
            }
        }
        check("06 Account is final with private final fields",
                Modifier.isFinal(Account.class.getModifiers()) && fieldsFinal);

        // --- load (try-with-resources + wrapping)
        StatementService service = new StatementService();
        FakeFileReader ok = new FakeFileReader(List.of(
                "001,DEPOSIT,5000000",
                "001,WITHDRAW,2000000",
                "002,WITHDRAW,15000000",
                "001,WITHDRAW,3000000",
                "003,WITHDRAW,12000000",
                "002,WITHDRAW,11000000"), false);
        List<Transaction> txs = service.load(ok);
        check("07 load parses 6 transactions", txs.size() == 6
                && txs.get(2).equals(new Transaction("002", "WITHDRAW", 15_000_000)));
        check("08 reader closed after success", ok.isClosed());

        FakeFileReader broken = new FakeFileReader(List.of(), true);
        try {
            service.load(broken);
            check("09 IOException wrapped in IllegalStateException with cause", false);
        } catch (IllegalStateException e) {
            check("09 IOException wrapped in IllegalStateException with cause",
                    e.getCause() instanceof IOException);
        }
        check("10 reader closed after failure", broken.isClosed());

        // --- streams
        String fromRequest = new String("001");
        check("11 transactionsOf works with a String from a request",
                service.transactionsOf(txs, fromRequest).size() == 3);
        check("12 totalWithdrawn sums money of one account",
                service.totalWithdrawn(txs, new String("001")) == 5_000_000);
        check("13 suspiciousAccounts distinct, first-seen order",
                service.suspiciousAccounts(txs).equals(List.of("002", "003")));

        // --- Result<T> + Map
        Map<String, Long> balances = new HashMap<>();
        balances.put("001", 1000L);
        Result<Long> found = service.balanceOf(balances, "001");
        Long data = found.getData(); // compiles only if Result is generic
        Result<Long> missing = service.balanceOf(balances, "999");
        check("14 balanceOf found / not found",
                found.isSuccess() && data == 1000L && found.getError() == null
                        && !missing.isSuccess() && missing.getData() == null
                        && "Account not found: 999".equals(missing.getError()));

        System.out.println("SCORE: " + passed + "/" + total);
    }
}
