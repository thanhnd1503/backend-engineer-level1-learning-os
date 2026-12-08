package search;

import java.util.Arrays;

// "AI-generated" version for Part 2 of the task. Do not edit; review it in README.md.
// Prompt given to the AI: "Write Java methods that find the first transaction time
// >= from with binary search, and count the transactions in [from, to)."
public class AiStatementSearch {

    public static int firstAtOrAfter(long[] times, long from) {
        if (times == null) {
            throw new IllegalArgumentException("times must not be null");
        }
        Arrays.sort(times); // make sure the input is sorted

        int lo = 0;
        int hi = times.length;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (times[mid] == from) {
                return mid; // found it, no need to search further
            } else if (times[mid] < from) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }

    public static int countInRange(long[] times, long from, long to) {
        return firstAtOrAfter(times, to) - firstAtOrAfter(times, from);
    }
}
