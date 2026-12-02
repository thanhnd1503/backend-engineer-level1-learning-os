package bigo;

// Provided by the agent. Do not edit. Checks correctness, then times both methods.
public class DuplicateCheck {
    private static int passed = 0;
    private static int total = 0;

    private static void check(String name, boolean ok) {
        total++;
        if (ok) {
            passed++;
        }
        System.out.println((ok ? "PASS " : "FAIL ") + name);
    }

    private static boolean same(String a, String b) {
        return a == null ? b == null : a.equals(b);
    }

    private static void checkBoth(String name, String[] ids, String expected) {
        check(name + " (slow)", same(DuplicateFinder.findFirstDuplicateSlow(ids), expected));
        check(name + " (fast)", same(DuplicateFinder.findFirstDuplicateFast(ids), expected));
    }

    public static void main(String[] args) {
        checkBoth("01 empty array", new String[] {}, null);
        checkBoth("02 one element", new String[] { "T1" }, null);
        checkBoth("03 no duplicate", new String[] { "T1", "T2", "T3" }, null);
        checkBoth("04 simple duplicate", new String[] { "T1", "T2", "T1" }, "T1");
        checkBoth("05 first SEEN-AGAIN wins", new String[] { "T1", "T2", "T2", "T1" }, "T2");
        // IDs read from a request are new String objects
        checkBoth("06 equal content, different objects",
                new String[] { new String("T9"), "T8", new String("T9") }, "T9");

        try {
            DuplicateFinder.findFirstDuplicateSlow(null);
            check("07 null input throws IllegalArgumentException (slow)", false);
        } catch (IllegalArgumentException e) {
            check("07 null input throws IllegalArgumentException (slow)", true);
        }
        try {
            DuplicateFinder.findFirstDuplicateFast(null);
            check("07 null input throws IllegalArgumentException (fast)", false);
        } catch (IllegalArgumentException e) {
            check("07 null input throws IllegalArgumentException (fast)", true);
        }

        System.out.println("SCORE: " + passed + "/" + total);

        // Timing: no duplicates is the worst case (must look at everything)
        System.out.println("--- timing, worst case (no duplicates)");
        for (int n : new int[] { 10_000, 20_000, 40_000 }) {
            String[] ids = new String[n];
            for (int i = 0; i < n; i++) {
                ids[i] = "T" + i;
            }
            long t0 = System.nanoTime();
            DuplicateFinder.findFirstDuplicateSlow(ids);
            long slowMs = (System.nanoTime() - t0) / 1_000_000;

            t0 = System.nanoTime();
            DuplicateFinder.findFirstDuplicateFast(ids);
            long fastMs = (System.nanoTime() - t0) / 1_000_000;

            System.out.println("n = " + n + " slow: " + slowMs + " ms fast: " + fastMs +
                    " ms");
        }
    }
}
