package bigo;

import java.util.HashSet;

public class DuplicateFinder {
    public static String findFirstDuplicateSlow(String[] ids) {
        if (ids == null) {
            throw new IllegalArgumentException("ids cannot be null");
        }
        for (int i = 1; i < ids.length; i++) {
            for (int j = 0; j <= i - 1; j++) {
                if (ids[i].equals(ids[j])) {
                    return ids[i];
                }
            }
        }
        return null;
    }

    public static String findFirstDuplicateFast(String[] ids) {
        if (ids == null) {
            throw new IllegalArgumentException("ids cannot be null");
        }
        HashSet<String> seen = new HashSet<>();
        for (String id : ids) {
            if (seen.contains(id)) {
                return id;
            }
            seen.add(id);
        }
        return null;
    }
}
