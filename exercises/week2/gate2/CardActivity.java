package gate2;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

public class CardActivity {
    private static final Pattern AMOUNT_PATTERN = Pattern.compile("[+-]0*[1-9]\\d*");

    public static String firstOneTimeMerchant(String[] merchants) {
        if (merchants == null) {
            throw new IllegalArgumentException("Merchants array cannot be null");
        }
        Map<String, Integer> merchantCount = new HashMap<>();
        for (String m : merchants) {
            if (m == null) {
                throw new IllegalArgumentException("Merchant name cannot be null");
            }
            merchantCount.put(m, merchantCount.getOrDefault(m, 0) + 1);
        }
        for (String m : merchants) {
            if (merchantCount.get(m) == 1) {
                return m;
            }
        }
        return null;
    }

    public static long finalBalance(long startBalance, String[] ops) {
        long balance = startBalance;
        if (ops == null) {
            throw new IllegalArgumentException("Operations array cannot be null");
        }
        Deque<Long> operationStack = new ArrayDeque<>();
        for (int i = 0; i < ops.length; i++) {
            String op = ops[i];
            validateOperation(op);
            if (op.equals("UNDO")) {
                if (operationStack.isEmpty()) {
                    throw new IllegalArgumentException("UNDO operation cannot be performed at index " + i
                            + " as there are no previous operations to undo.");
                } else {
                    long lastOp = operationStack.pop();
                    balance -= lastOp;
                }
            } else {
                long amount = Long.parseLong(op);
                operationStack.push(amount);
                balance += amount;
            }
        }
        return balance;
    }

    private static void validateOperation(String op) {
        if (op == null) {
            throw new IllegalArgumentException("Operation cannot be null");
        }
        if (op.equals("UNDO")) {
            return;
        }
        if (!AMOUNT_PATTERN.matcher(op).matches()) {
            throw new IllegalArgumentException("Invalid operation: \"" + op + "\"");
        }
    }

}
