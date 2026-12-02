package hashing;

import java.util.Arrays;

// Provided by the agent. Do not edit. Checks correctness, then times both methods.
public class PairCheck {
    private static int passed = 0;
    private static int total = 0;

    private static void check(String name, boolean ok) {
        total++;
        if (ok) {
            passed++;
        }
        System.out.println((ok ? "PASS " : "FAIL ") + name);
    }

    private static String show(int[] r) {
        return r == null ? "null" : Arrays.toString(r);
    }

    private static void checkBoth(String name, long[] amounts, long target, int[] expected) {
        int[] slow = PairFinder.findPairSlow(amounts, target);
        int[] fast = PairFinder.findPairFast(amounts, target);
        check(name + " (slow) -> got " + show(slow), Arrays.equals(slow, expected));
        check(name + " (fast) -> got " + show(fast), Arrays.equals(fast, expected));
    }

    public static void main(String[] args) {
        checkBoth("01 example", new long[] { 300, 700, 200, 500 }, 1000, new int[] { 0, 1 });
        checkBoth("02 pair at the end", new long[] { 100, 200, 300, 900 }, 1200, new int[] { 2, 3 });
        checkBoth("03 no pair", new long[] { 100, 200, 300 }, 1000, null);
        checkBoth("04 empty", new long[] {}, 1000, null);
        checkBoth("05 one payment", new long[] { 500 }, 1000, null);
        checkBoth("06 same payment cannot be used twice", new long[] { 500, 100 },
                1000, null);
        checkBoth("07 two equal payments", new long[] { 500, 100, 500 }, 1000, new int[] { 0, 2 });
        checkBoth("08 first completing j wins", new long[] { 100, 900, 400, 600 },
                1000, new int[] { 0, 1 });
        checkBoth("09 smallest i for that j", new long[] { 300, 300, 700 }, 1000, new int[] { 0, 2 });
        checkBoth("10 refund and zero", new long[] { -200, 0, 1200, 1000 }, 1000, new int[] { 0, 2 });

        try {
            PairFinder.findPairSlow(null, 1000);
            check("11 null throws IllegalArgumentException (slow)", false);
        } catch (IllegalArgumentException e) {
            check("11 null throws IllegalArgumentException (slow)", true);
        }
        try {
            PairFinder.findPairFast(null, 1000);
            check("11 null throws IllegalArgumentException (fast)", false);
        } catch (IllegalArgumentException e) {
            check("11 null throws IllegalArgumentException (fast)", true);
        }

        System.out.println("SCORE: " + passed + "/" + total);

        System.out.println("--- timing, worst case (no pair)");
        for (int n : new int[] { 10_000, 20_000, 40_000 }) {
            long[] amounts = new long[n];
            for (int i = 0; i < n; i++) {
                amounts[i] = i + 1;
            }
            long t0 = System.nanoTime();
            PairFinder.findPairSlow(amounts, -1);
            long slowMs = (System.nanoTime() - t0) / 1_000_000;
            t0 = System.nanoTime();
            PairFinder.findPairFast(amounts, -1);
            long fastMs = (System.nanoTime() - t0) / 1_000_000;
            System.out.println("n = " + n + " slow: " + slowMs + " ms fast: " + fastMs +
                    " ms");
        }
    }
}
