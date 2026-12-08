package search;

import java.util.Arrays;

// Provided by the agent. Do not edit. Checks StatementSearch, then times it.
public class SearchCheck {
    private static int passed = 0;
    private static int total = 0;

    private static void check(String name, boolean ok) {
        total++;
        if (ok) {
            passed++;
        }
        System.out.println((ok ? "PASS " : "FAIL ") + name);
    }

    private static void first(String name, long[] times, long from, int expected) {
        long[] copy = times.clone();
        try {
            int got = StatementSearch.firstAtOrAfter(times, from);
            check(name + " -> got " + got, got == expected && Arrays.equals(times, copy));
        } catch (RuntimeException e) {
            check(name + " -> threw " + e.getClass().getSimpleName(), false);
        }
    }

    private static void count(String name, long[] times, long from, long to, int expected) {
        long[] copy = times.clone();
        try {
            int got = StatementSearch.countInRange(times, from, to);
            check(name + " -> got " + got, got == expected && Arrays.equals(times, copy));
        } catch (RuntimeException e) {
            check(name + " -> threw " + e.getClass().getSimpleName(), false);
        }
    }

    private static void throwsIae(String name, Runnable call) {
        try {
            call.run();
            check(name + " -> no exception", false);
        } catch (IllegalArgumentException e) {
            check(name, true);
        } catch (RuntimeException e) {
            check(name + " -> threw " + e.getClass().getSimpleName(), false);
        }
    }

    public static void main(String[] args) {
        long[] t = { 100, 200, 200, 200, 300, 500 };

        first("01 value in the middle", t, 300, 4);
        first("02 duplicates: the FIRST 200", t, 200, 1);
        first("03 value between elements", t, 250, 4);
        first("04 smaller than all", t, 50, 0);
        first("05 equal to the first", t, 100, 0);
        first("06 equal to the last", t, 500, 5);
        first("07 larger than all", t, 900, 6);
        first("08 empty array", new long[] {}, 100, 0);
        first("09 one element, smaller", new long[] { 100 }, 50, 0);
        first("10 one element, larger", new long[] { 100 }, 150, 1);
        first("11 all equal", new long[] { 7, 7, 7, 7 }, 7, 0);
        first("12 negative values", new long[] { -300, -200, -100 }, -200, 1);
        first("13 Long.MAX_VALUE", new long[] { 1, Long.MAX_VALUE }, Long.MAX_VALUE, 1);

        count("14 range [200, 300) excludes 300", t, 200, 300, 3);
        count("15 range [200, 301) includes 300", t, 200, 301, 4);
        count("16 range covers everything", t, 0, 1000, 6);
        count("17 range between elements", t, 210, 290, 0);
        count("18 from == to is empty", t, 200, 200, 0);
        count("19 empty array", new long[] {}, 0, 1000, 0);

        throwsIae("20 firstAtOrAfter(null) throws IllegalArgumentException",
                () -> StatementSearch.firstAtOrAfter(null, 1));
        throwsIae("21 countInRange(null) throws IllegalArgumentException",
                () -> StatementSearch.countInRange(null, 1, 2));
        throwsIae("22 from > to throws IllegalArgumentException",
                () -> StatementSearch.countInRange(t, 300, 200));

        System.out.println("SCORE: " + passed + "/" + total);

        System.out.println("--- timing: 20000 queries");
        for (int n : new int[] { 100_000, 200_000, 400_000 }) {
            long[] big = new long[n];
            for (int i = 0; i < n; i++) {
                big[i] = i * 10L;
            }
            long t0 = System.nanoTime();
            long sum = 0;
            for (int q = 0; q < 20_000; q++) {
                sum += StatementSearch.firstAtOrAfter(big, (q * 7919L) % (n * 10L));
            }
            long ms = (System.nanoTime() - t0) / 1_000_000;
            System.out.println("n = " + n + ": " + ms + " ms (checksum " + sum + ")");
        }
    }
}
