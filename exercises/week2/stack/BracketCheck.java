package stack;

// Provided by the agent. Do not edit. Checks correctness of FormulaValidator.isBalanced.
public class BracketCheck {
    private static int passed = 0;
    private static int total = 0;

    private static void check(String name, boolean ok) {
        total++;
        if (ok) {
            passed++;
        }
        System.out.println((ok ? "PASS " : "FAIL ") + name);
    }

    private static void expect(String name, String formula, boolean expected) {
        try {
            boolean got = FormulaValidator.isBalanced(formula);
            check(name + " -> got " + got, got == expected);
        } catch (RuntimeException e) {
            check(name + " -> threw " + e.getClass().getSimpleName(), false);
        }
    }

    public static void main(String[] args) {
        expect("01 simple pair", "(amount)", true);
        expect("02 nested, three types", "{fee: [rate * (amount + 1)]}", true);
        expect("03 empty string", "", true);
        expect("04 no brackets", "amount * 2", true);
        expect("05 wrong type", "(amount]", false);
        expect("06 crossed order", "([amount)]", false);
        expect("07 closing first", ")amount(", false);
        expect("08 only closing", "]", false);
        expect("09 opening left at the end", "((amount)", false);
        expect("10 extra closing at the end", "(amount))", false);
        expect("11 side by side", "(a)[b]{c}", true);

        try {
            FormulaValidator.isBalanced(null);
            check("12 null throws IllegalArgumentException", false);
        } catch (IllegalArgumentException e) {
            check("12 null throws IllegalArgumentException", true);
        } catch (RuntimeException e) {
            check("12 null throws IllegalArgumentException -> threw "
                    + e.getClass().getSimpleName(), false);
        }

        int n = 200_000;
        String deep = "(".repeat(n) + ")".repeat(n);
        expect("13 very deep nesting (n = " + n + ")", deep, true);
        expect("14 very deep, one missing", "(".repeat(n) + ")".repeat(n - 1), false);

        System.out.println("SCORE: " + passed + "/" + total);
    }
}
