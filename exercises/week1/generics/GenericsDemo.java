package generics;

import java.util.ArrayList;
import java.util.List;

// Part 2 (read and predict): code provided by the agent.
// Write your predictions for parts (1)-(3) and question (Q) BEFORE compiling/running.
public class GenericsDemo {

    // One response shape for every API; only the type of "data" changes
    static class ApiResponse<T> {
        private final boolean success;
        private final T data;

        ApiResponse(boolean success, T data) {
            this.success = success;
            this.data = data;
        }

        boolean isSuccess() {
            return success;
        }

        T getData() {
            return data;
        }
    }

    static <T extends Number> long sum(List<T> amounts) {
        long total = 0;
        for (T a : amounts) {
            total += a.longValue();
        }
        return total;
    }

    static <T> T first(List<T> list) {
        return list.get(0);
    }

    public static void main(String[] args) {
        System.out.println("--- (1) ApiResponse");
        ApiResponse<Long> balance = new ApiResponse<>(true, 1000L);
        ApiResponse<List<String>> history = new ApiResponse<>(true, List.of("T1", "T2", "T3"));

        Long b = balance.getData();
        System.out.println(b + 500);
        System.out.println(history.getData().size());
        System.out.println(first(history.getData()));

        // (Q) If you uncomment the next line, does it compile? Why?
        // String s = balance.getData();

        System.out.println("--- (2) sum");
        System.out.println(sum(List.of(100L, 200L)));
        System.out.println(sum(List.of(1, 2, 3)));

        System.out.println("--- (3) raw type");
        List<String> accounts = new ArrayList<>();
        accounts.add("001");
        List raw = accounts;
        raw.add(500);
        System.out.println(accounts.size());
        System.out.println(accounts);
        String second = accounts.get(1);
        System.out.println("second = " + second);
    }
}

// Predictions (write before compiling/running):
// (javac) Does javac print any message when compiling? If yes, what kind?
// NO
// (1)
// --- (1) ApiResponse
// 1500
// 3
// T1
// (Q)
// No, it does not compile because balance is an ApiResponse<Long>,
// so getData() returns a Long, not a String.
// (2)
// --- (2) sum
// 300
// 6
// (3)
// --- (3) raw type
// 2
// [001, 500]
// ClassCastException
