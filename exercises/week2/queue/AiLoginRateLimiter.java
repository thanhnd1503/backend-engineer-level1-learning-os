package queue;

import java.util.ArrayList;
import java.util.List;

// "AI-generated" version for Part 2 of the task. Do not edit; review it in README.md.
// Prompt given to the AI: "Write a Java login rate limiter: at most maxAttempts
// attempts per account in a sliding window of windowMs milliseconds."
public class AiLoginRateLimiter {
    private final long windowMs;
    private final int maxAttempts;
    private final List<Long> attempts = new ArrayList<>();
    private long lastNowMs = Long.MIN_VALUE;

    public AiLoginRateLimiter(long windowMs, int maxAttempts) {
        this.windowMs = windowMs;
        this.maxAttempts = maxAttempts;
    }

    public boolean tryAttempt(long nowMs) {
        if (nowMs < lastNowMs) {
            throw new IllegalArgumentException("Time went backwards");
        }
        lastNowMs = nowMs;

        // Drop attempts that are outside the window.
        while (!attempts.isEmpty() && attempts.get(0) < nowMs - windowMs) {
            attempts.remove(0);
        }

        // Record the attempt, then check the limit.
        attempts.add(nowMs);
        return attempts.size() <= maxAttempts;
    }
}
