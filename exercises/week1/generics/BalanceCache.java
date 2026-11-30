package generics;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Part 3 (review flawed code): written by the agent with planted defects,
// like code an AI assistant might generate. It compiles. Do not run it yet.
//
// Business rule: an in-memory cache keeps account balances
// (account number -> balance in VND, as long) for a banking API.
// - A wrong data type must be caught by javac, NOT in production.
// - Callers must get the balance with its real type, without guessing casts.
public class BalanceCache {

    private final Map<String, Long> balances = new HashMap<>();

    public void put(String accountNumber, long balance) {
        balances.put(accountNumber, balance);
    }

    public long getBalance(String accountNumber) {
        Long balance = balances.get(accountNumber);
        if (balance == null) {
            throw new IllegalArgumentException("Account not found: " + accountNumber);
        }
        return balance;
    }

    // Response returned to the API layer
    public static class Result<T> {
        private final boolean success;
        private final T data;

        public Result(boolean success, T data) {
            this.success = success;
            this.data = data;
        }

        public boolean isSuccess() {
            return success;
        }

        public T getData() {
            return data;
        }
    }

    public Result<Long> lookup(String accountNumber) {
        try {
            long balance = getBalance(accountNumber);
            return new Result<>(true, balance);
        } catch (IllegalArgumentException e) {
            return new Result<>(false, null);
        }
    }

    // Total of several balances, e.g. for a customer's dashboard
    public long total(List<Long> amounts) {
        long total = 0;
        for (Long a : amounts) {
            total += a;
        }
        return total;
    }
}

// Review notes (write here):
// For each defect: line, concrete failure scenario, and the fix.
// Defect 1: balances is declared as a raw Map, which allows putting any type of
// object into it. This can lead to ClassCastException at runtime when
// retrieving values. The fix is to declare it as Map<String, Long> to ensure
// type safety.
// Defect 2: Object data in the Result class allows any type of object to be
// stored, which can lead to ClassCastException when retrieving the data. The
// fix is to make Result a generic class, e.g., Result<T>, and use T for the
// data field and constructor parameter.
// Defect 3: List amounts is declared as a raw List, which allows adding any
// type of object into it. This can lead to ClassCastException at runtime when
// iterating over the list. The fix is to declare it as List<Long> to ensure
// type safety.
