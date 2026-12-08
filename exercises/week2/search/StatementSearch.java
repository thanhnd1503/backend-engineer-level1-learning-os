package search;

public class StatementSearch {
    public static int firstAtOrAfter(long[] sortedTimes, long from) {
        if (sortedTimes == null) {
            throw new IllegalArgumentException("times array is null");
        }
        int lo = 0;
        int hi = sortedTimes.length;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (sortedTimes[mid] < from) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }

    public static int countInRange(long[] sortedTimes, long from, long to) {
        if (sortedTimes == null) {
            throw new IllegalArgumentException("sortedTimes must not be null");
        }
        if (from > to) {
            throw new IllegalArgumentException("from must not be greater than to");
        }
        return firstAtOrAfter(sortedTimes, to) - firstAtOrAfter(sortedTimes, from);
    }
}