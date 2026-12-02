package strings;

// Provided by the agent. Do not edit. Checks correctness, then times mask() on long inputs.
public class MaskCheck {
    private static int passed = 0;
    private static int total = 0;

    private static void check(String name, boolean ok) {
        total++;
        if (ok) {
            passed++;
        }
        System.out.println((ok ? "PASS " : "FAIL ") + name);
    }

    private static void expect(String name, String input, String expected) {
        String actual;
        try {
            actual = CardMasker.mask(input);
        } catch (RuntimeException e) {
            actual = "threw " + e.getClass().getSimpleName();
        }
        check(name + " -> got " + actual, expected.equals(actual));
    }

    private static void expectIae(String name, String input) {
        try {
            CardMasker.mask(input);
            check(name + " throws IllegalArgumentException", false);
        } catch (IllegalArgumentException e) {
            boolean leaks = input != null && input.length() > 4
                    && e.getMessage() != null && e.getMessage().contains(input);
            check(name + " throws IllegalArgumentException without leaking the input", !leaks);
        } catch (RuntimeException e) {
            check(name + " threw " + e.getClass().getSimpleName() + " instead of IllegalArgumentException", false);
        }
    }

    public static void main(String[] args) {
        expect("01 16 digits", "1234567890123456", "************3456");
        expect("02 5 digits", "12345", "*2345");
        expect("03 exactly 4 digits", "1234", "1234");
        expect("04 1 digit", "7", "7");
        expect("05 leading zeros kept as digits", "0000111122223333", "************3333");
        expectIae("06 null", null);
        expectIae("07 empty", "");
        expectIae("08 spaces", "1234 5678 9012 3456");
        expectIae("09 letter", "12345678901234X6");
        expectIae("10 short with letter", "12a4");
        System.out.println("SCORE: " + passed + "/" + total);

        System.out.println("--- timing (very long input, to make the cost visible)");
        for (int n : new int[] { 20_000, 40_000, 80_000 }) {
            String digits = "7".repeat(n);
            long t0 = System.nanoTime();
            CardMasker.mask(digits);
            long ms = (System.nanoTime() - t0) / 1_000_000;
            System.out.println("n = " + n + "  mask: " + ms + " ms");
        }
    }
}
