package gate2;

// Provided by the agent. Do not edit. Week 2 gate check for CardActivity.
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

    private static void merchant(String name, String[] merchants, String expected) {
        String[] copy = merchants.clone();
        try {
            String got = CardActivity.firstOneTimeMerchant(merchants);
            boolean same = expected == null ? got == null : expected.equals(got);
            check(name + " -> got " + got, same && java.util.Arrays.equals(merchants, copy));
        } catch (RuntimeException e) {
            check(name + " -> threw " + e.getClass().getSimpleName(), false);
        }
    }

    private static void balance(String name, long start, String[] ops, long expected) {
        try {
            long got = CardActivity.finalBalance(start, ops);
            check(name + " -> got " + got, got == expected);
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
        // Part A
        merchant("A01 example", new String[] { "Grab", "Shopee", "Grab", "Tiki" }, "Shopee");
        merchant("A02 no one-time merchant", new String[] { "Grab", "Tiki", "Tiki", "Grab" }, null);
        merchant("A03 empty", new String[] {}, null);
        merchant("A04 one merchant", new String[] { "Grab" }, "Grab");
        merchant("A05 one-time merchant at the end", new String[] { "Grab", "Grab", "Tiki", "Tiki", "Be" },
                "Be");
        merchant("A06 repeated later, not one-time", new String[] { "Tiki", "Grab", "Tiki", "Be" }, "Grab");
        merchant("A07 case-sensitive", new String[] { "Grab", "grab", "Grab" }, "grab");
        merchant("A08 same content, different objects",
                new String[] { new String("Grab"), "Tiki", new String("Grab") }, "Tiki");
        merchant("A09 input order, not map order",
                new String[] { "Zalo", "Momo", "Vnpay", "Apple", "Zalo", "Bank", "Coffee", "Momo" }, "Vnpay");
        merchant("A10 three times is not one-time", new String[] { "Be", "Be", "Be", "Tiki" }, "Tiki");
        throwsIae("A11 null array throws IllegalArgumentException",
                () -> CardActivity.firstOneTimeMerchant(null));
        throwsIae("A12 null element throws IllegalArgumentException",
                () -> CardActivity.firstOneTimeMerchant(new String[] { "Grab", null }));

        // Part B
        balance("B01 example", 1000, new String[] { "+500", "-200", "UNDO" }, 1500);
        balance("B02 no operations", 1000, new String[] {}, 1000);
        balance("B03 two UNDOs undo the two latest", 1000, new String[] { "+100", "+20", "+3", "UNDO", "UNDO" },
                1100);
        balance("B04 UNDO everything", 0, new String[] { "+100", "-30", "UNDO", "UNDO" }, 0);
        balance("B05 new operation after UNDO", 0, new String[] { "+100", "UNDO", "+5", "-1", "UNDO" }, 5);
        balance("B06 balance may go negative", 100, new String[] { "-300" }, -200);
        balance("B07 multi-digit amounts", 0, new String[] { "+1000000", "-999999" }, 1);
        throwsIae("B08 null ops throws IllegalArgumentException",
                () -> CardActivity.finalBalance(0, null));
        throwsIae("B09 null element throws IllegalArgumentException",
                () -> CardActivity.finalBalance(0, new String[] { "+1", null }));
        throwsIae("B10 UNDO with nothing to undo throws IllegalArgumentException",
                () -> CardActivity.finalBalance(0, new String[] { "UNDO" }));
        throwsIae("B11 extra UNDO throws IllegalArgumentException",
                () -> CardActivity.finalBalance(0, new String[] { "+5", "UNDO", "UNDO" }));
        throwsIae("B12 lowercase undo throws IllegalArgumentException",
                () -> CardActivity.finalBalance(0, new String[] { "+5", "undo" }));
        throwsIae("B13 no sign throws IllegalArgumentException",
                () -> CardActivity.finalBalance(0, new String[] { "100" }));
        throwsIae("B14 sign only throws IllegalArgumentException",
                () -> CardActivity.finalBalance(0, new String[] { "+" }));
        throwsIae("B15 zero amount throws IllegalArgumentException",
                () -> CardActivity.finalBalance(0, new String[] { "+0" }));
        throwsIae("B16 letters throw IllegalArgumentException",
                () -> CardActivity.finalBalance(0, new String[] { "+12a" }));
        throwsIae("B17 empty string throws IllegalArgumentException",
                () -> CardActivity.finalBalance(0, new String[] { "" }));
        throwsIae("B18 two signs throw IllegalArgumentException",
                () -> CardActivity.finalBalance(0, new String[] { "+-5" }));

        System.out.println("SCORE: " + passed + "/" + total);

        System.out.println("--- timing (must grow about x2 when n doubles)");
        for (int n : new int[] { 50_000, 100_000, 200_000 }) {
            String[] m = new String[n];
            String[] ops = new String[n];
            for (int i = 0; i < n; i++) {
                m[i] = "M" + (i / 2);
                ops[i] = (i % 3 == 2) ? "UNDO" : "+" + (i + 1);
            }
            m[n - 1] = "LAST";
            long t0 = System.nanoTime();
            CardActivity.firstOneTimeMerchant(m);
            long aMs = (System.nanoTime() - t0) / 1_000_000;
            t0 = System.nanoTime();
            CardActivity.finalBalance(0, ops);
            long bMs = (System.nanoTime() - t0) / 1_000_000;
            System.out.println("n = " + n + "  A: " + aMs + " ms  B: " + bMs + " ms");
        }
    }
}
