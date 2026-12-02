package strings;

public class CardMasker {
    public static String mask(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Input string cannot be null or empty");
        }

        for (char c : str.toCharArray()) {
            if (!Character.isDigit(c)) {
                throw new IllegalArgumentException("Input string must contain only digits");
            }
        }
        if (str.length() <= 4) {
            return str;
        }

        StringBuilder masked = new StringBuilder();
        for (int i = 0; i < str.length() - 4; i++) {
            masked.append('*');
        }
        masked.append(str.substring(str.length() - 4));
        return masked.toString();
    }
}
