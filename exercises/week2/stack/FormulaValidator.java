package stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class FormulaValidator {
    public static boolean isBalanced(String formula) {
        if (formula == null) {
            throw new IllegalArgumentException("Formula cannot be null");
        }
        Deque<Character> stack = new ArrayDeque<>();
        for (char ch : formula.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if ((ch == ')' && top != '(') ||
                        (ch == '}' && top != '{') ||
                        (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
