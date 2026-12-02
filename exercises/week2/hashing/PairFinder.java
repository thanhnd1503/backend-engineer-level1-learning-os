package hashing;

import java.util.HashMap;
import java.util.Map;

public class PairFinder {

    private static void checkInput(long[] amounts) {
        if (amounts == null) {
            throw new IllegalArgumentException("amounts must not be null");
        }
    }

    public static int[] findPairSlow(long[] amounts, long total) {
        checkInput(amounts);
        for (int i = 1; i < amounts.length; i++) {
            for (int j = 0; j < i; j++) {
                if (amounts[i] + amounts[j] == total) {
                    return new int[] { j, i };
                }
            }
        }
        return null;
    }

    public static int[] findPairFast(long[] amounts, long total) {
        checkInput(amounts);
        Map<Long, Integer> seen = new HashMap<>();
        for (int i = 0; i < amounts.length; i++) {
            Integer j = seen.get(total - amounts[i]);
            if (j != null) {
                return new int[] { j, i };
            }
            seen.putIfAbsent(amounts[i], i);
        }
        return null;
    }
}
