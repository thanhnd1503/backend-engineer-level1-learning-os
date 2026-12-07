package queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class LoginRateLimiter {
    private final long windowMs;
    private final int maxAttempts;
    private final Deque<Long> attempts = new ArrayDeque<>();
    private long lastNowMs;
    private boolean hasPrevious = false;

    public LoginRateLimiter(long windowMs, int maxAttempts) {
        if (windowMs <= 0 || maxAttempts <= 0) {
            throw new IllegalArgumentException("Window and max attempts must be positive");
        }
        this.windowMs = windowMs;
        this.maxAttempts = maxAttempts;
    }

    public boolean tryAttempt(long nowMs) {
        if (hasPrevious && nowMs < lastNowMs) {
            throw new IllegalArgumentException(
                    "Time went backwards: " + nowMs + " < " + lastNowMs);
        }
        lastNowMs = nowMs;
        hasPrevious = true;

        while (!attempts.isEmpty() && isExpired(attempts.peekFirst(), nowMs)) {
            attempts.pollFirst();
        }

        if (attempts.size() < maxAttempts) {
            attempts.addLast(nowMs);
            return true;
        }
        return false;
    }

    private boolean isExpired(long t, long nowMs) {
        long age = nowMs - t;
        return age < 0 || age >= windowMs;
    }

}
