package queue;

// Provided by the agent. Do not edit. Checks correctness of LoginRateLimiter, then times it.
public class RateLimitCheck {
    private static int passed = 0;
    private static int total = 0;

    private static void check(String name, boolean ok) {
        total++;
        if (ok) {
            passed++;
        }
        System.out.println((ok ? "PASS " : "FAIL ") + name);
    }

    // Runs the attempts in order and compares every answer.
    private static void expect(String name, long windowMs, int maxAttempts,
            long[] times, boolean[] expected) {
        try {
            LoginRateLimiter limiter = new LoginRateLimiter(windowMs, maxAttempts);
            StringBuilder got = new StringBuilder();
            boolean ok = true;
            for (int i = 0; i < times.length; i++) {
                boolean r = limiter.tryAttempt(times[i]);
                got.append(r ? "T" : "F");
                if (r != expected[i]) {
                    ok = false;
                }
            }
            check(name + " -> got " + got, ok);
        } catch (RuntimeException e) {
            check(name + " -> threw " + e.getClass().getSimpleName(), false);
        }
    }

    private static void expectBadConfig(String name, long windowMs, int maxAttempts) {
        try {
            new LoginRateLimiter(windowMs, maxAttempts);
            check(name + " -> no exception", false);
        } catch (IllegalArgumentException e) {
            check(name, true);
        } catch (RuntimeException e) {
            check(name + " -> threw " + e.getClass().getSimpleName(), false);
        }
    }

    public static void main(String[] args) {
        expect("01 example from README", 1000, 3,
                new long[] { 0, 100, 200, 300, 1000 },
                new boolean[] { true, true, true, false, true });
        expect("02 attempt exactly windowMs ago has expired", 1000, 1,
                new long[] { 0, 1000 },
                new boolean[] { true, true });
        expect("03 attempt windowMs - 1 ago still counts", 1000, 1,
                new long[] { 0, 999 },
                new boolean[] { true, false });
        expect("04 same timestamp several times", 1000, 2,
                new long[] { 5, 5, 5 },
                new boolean[] { true, true, false });
        expect("05 rejected attempts are not counted", 1000, 2,
                new long[] { 0, 1, 500, 999, 1000, 1001 },
                new boolean[] { true, true, false, false, true, true });
        expect("06 many attempts expire at once", 10, 3,
                new long[] { 0, 1, 2, 100, 101, 102, 103 },
                new boolean[] { true, true, true, true, true, true, false });
        expect("07 maxAttempts = 1", 1000, 1,
                new long[] { 0, 1, 1000 },
                new boolean[] { true, false, true });
        expect("08 first attempt at a large timestamp", 1000, 1,
                new long[] { 1_700_000_000_000L },
                new boolean[] { true });

        expectBadConfig("09 windowMs = 0 throws IllegalArgumentException", 0, 3);
        expectBadConfig("10 windowMs < 0 throws IllegalArgumentException", -1000, 3);
        expectBadConfig("11 maxAttempts = 0 throws IllegalArgumentException", 1000, 0);

        try {
            LoginRateLimiter l = new LoginRateLimiter(1000, 2);
            l.tryAttempt(500);
            l.tryAttempt(100);
            check("12 time goes backwards throws IllegalArgumentException -> no exception", false);
        } catch (IllegalArgumentException e) {
            check("12 time goes backwards throws IllegalArgumentException", true);
        } catch (RuntimeException e) {
            check("12 time goes backwards throws IllegalArgumentException -> threw "
                    + e.getClass().getSimpleName(), false);
        }

        try {
            LoginRateLimiter l = new LoginRateLimiter(1000, 1);
            l.tryAttempt(100);
            l.tryAttempt(200); // rejected
            l.tryAttempt(150); // earlier than the previous CALL
            check("13 backwards after a rejected attempt throws IllegalArgumentException -> no exception",
                    false);
        } catch (IllegalArgumentException e) {
            check("13 backwards after a rejected attempt throws IllegalArgumentException", true);
        } catch (RuntimeException e) {
            check("13 backwards after a rejected attempt throws IllegalArgumentException -> threw "
                    + e.getClass().getSimpleName(), false);
        }

        System.out.println("SCORE: " + passed + "/" + total);

        System.out.println("--- timing: 1 attempt per ms, windowMs = maxAttempts");
        for (int max : new int[] { 10_000, 20_000, 40_000 }) {
            LoginRateLimiter l = new LoginRateLimiter(max, max);
            long t0 = System.nanoTime();
            for (int t = 0; t < 200_000; t++) {
                l.tryAttempt(t);
            }
            long ms = (System.nanoTime() - t0) / 1_000_000;
            System.out.println("maxAttempts = " + max + ", 200000 attempts: " + ms + " ms");
        }
    }
}
