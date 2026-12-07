# Week 2 — Task 5: Limit login attempts (queue)

## Business context

An attacker can try thousands of passwords on one CareerBank account. To slow this down,
the login service allows at most `maxAttempts` attempts per account inside a sliding time
window of `windowMs` milliseconds. Extra attempts are rejected without checking the password.

The oldest attempt always leaves the window first, so the attempts are kept in a queue (FIFO).

## Rules

- Constructor `LoginRateLimiter(long windowMs, int maxAttempts)`:
  `windowMs <= 0` or `maxAttempts <= 0` → throw `IllegalArgumentException`.
- `boolean tryAttempt(long nowMs)`, called once per login attempt:
  1. An earlier attempt at time `t` has EXPIRED if `t <= nowMs - windowMs`. Expired attempts no longer count.
  2. If the attempts that still count are fewer than `maxAttempts` → record this attempt and return `true`.
  3. Otherwise → return `false` and do NOT record it (a rejected attempt does not count).
- Time never goes backwards: if `nowMs` is smaller than the `nowMs` of the PREVIOUS call
  (accepted or rejected) → throw `IllegalArgumentException`. The same `nowMs` again is allowed.

Example: `windowMs = 1000`, `maxAttempts = 3`
- `tryAttempt(0)` → `true`
- `tryAttempt(100)` → `true`
- `tryAttempt(200)` → `true`
- `tryAttempt(300)` → `false` (3 attempts already count)
- `tryAttempt(1000)` → `true` (the attempt at 0 has expired: 0 <= 1000 - 1000)

## What to write

Class `LoginRateLimiter` in package `queue`: the constructor and `tryAttempt`.
Use `Deque<Long>` with `ArrayDeque` as the queue (`offerLast`, `peekFirst`, `pollFirst`, `size`, `isEmpty`).

## Before coding (name AND fill the cases yourself)

No case names are given this time. Read each rule and ask: which input could break it?
Write each case as: `name: input → expected result, because ...`
For `tryAttempt`, an input is a configuration plus a sequence of calls, for example
`window 1000, max 3: 0, 100, 200, 300 → T, T, T, F`.
Do not open `RateLimitCheck.java` before this section is done.

**Edge cases:**
- windowMs is zero: `new LoginRateLimiter(0, 3)` → throw `IllegalArgumentException`, because the rules require `windowMs > 0`.
- windowMs is negative: `new LoginRateLimiter(-1, 3)` → throw `IllegalArgumentException`, for the same reason.
- maxAttempts is zero: `new LoginRateLimiter(1000, 0)` → throw `IllegalArgumentException`, because the rules require `maxAttempts > 0`.
- maxAttempts is negative: `new LoginRateLimiter(1000, -5)` → throw `IllegalArgumentException`, for the same reason.
- smallest valid values: `new LoginRateLimiter(1, 1)` → created successfully, because both values are greater than 0.
- one millisecond before expiry (`windowMs = 1000, maxAttempts = 1`): `tryAttempt(0)`, `tryAttempt(999)` → `true`, `false`, because `0 <= 999 - 1000` is false, so the attempt at 0 still counts.
- exactly on the expiry boundary (`windowMs = 1000, maxAttempts = 1`): `tryAttempt(0)`, `tryAttempt(1000)` → `true`, `true`, because `0 <= 1000 - 1000` is true, so the attempt at 0 has expired. Using `<` instead of `<=` would wrongly give `false`.
- smallest window (`windowMs = 1, maxAttempts = 1`): `tryAttempt(0)`, `tryAttempt(0)`, `tryAttempt(1)` → `true`, `false`, `true`, because the attempt at 0 expires at exactly 1.
- rejected attempt is not recorded (`windowMs = 1000, maxAttempts = 1`): `tryAttempt(0)`, `tryAttempt(500)`, `tryAttempt(1000)` → `true`, `false`, `true`, because only the attempt at 0 was recorded, and it has expired at 1000. If the rejected attempt at 500 were recorded, the last call would wrongly return `false`.
- several attempts expire at once (`windowMs = 1000, maxAttempts = 3`): `tryAttempt(0)`, `tryAttempt(100)`, `tryAttempt(200)`, then `tryAttempt(5000)` four times → `true`, `true`, `true`, then `true`, `true`, `true`, `false`, because all three old attempts must be removed. Removing only one expired attempt per call would wrongly give `false` too early.
- only some attempts expire (`windowMs = 1000, maxAttempts = 3`): `tryAttempt(0)`, `tryAttempt(100)`, `tryAttempt(200)`, then `tryAttempt(1100)` three times → `true`, `true`, `true`, then `true`, `true`, `false`, because at 1100 the attempts at 0 and 100 have expired but the attempt at 200 still counts.
- same nowMs repeated (`windowMs = 1000, maxAttempts = 3`): `tryAttempt(0)` four times → `true`, `true`, `true`, `false`, because the same `nowMs` is allowed and the limit is still 3.
- attempts with the same time expire together (`windowMs = 1000, maxAttempts = 3`): `tryAttempt(0)` three times, then `tryAttempt(1000)` four times → `true`, `true`, `true`, then `true`, `true`, `true`, `false`, because all three attempts at 0 leave the window at 1000.
- sliding window, not fixed window (`windowMs = 1000, maxAttempts = 2`): `tryAttempt(900)`, `tryAttempt(999)`, `tryAttempt(1001)` → `true`, `true`, `false`, because the attempts at 900 and 999 are still inside the last 1000 ms. A fixed window starting at 1000 would wrongly say `true`.
- window keeps sliding (continuing the case above): `tryAttempt(1900)`, `tryAttempt(1950)`, `tryAttempt(1999)` → `true`, `false`, `true`, because 900 expires at 1900 and 999 expires at 1999.
- time goes backwards after an accepted attempt (`windowMs = 1000, maxAttempts = 3`): `tryAttempt(100)`, `tryAttempt(99)` → `true`, then throw `IllegalArgumentException`, because 99 is smaller than the previous `nowMs`.
- time goes backwards after a rejected attempt (`windowMs = 1000, maxAttempts = 1`): `tryAttempt(0)`, `tryAttempt(500)`, `tryAttempt(400)` → `true`, `false`, then throw `IllegalArgumentException`, because the previous call was at 500, even though it was rejected. Comparing only against the last accepted attempt (0) would wrongly allow 400.
- a call that throws does not change the state (`windowMs = 1000, maxAttempts = 3`): `tryAttempt(500)`, `tryAttempt(100)`, `tryAttempt(500)` → `true`, throw `IllegalArgumentException`, `true`, because the failed call must not update the previous `nowMs` or the queue.
- very first call (`windowMs = 1000, maxAttempts = 3`): `tryAttempt(0)` → `true`, because there is no previous call to compare against. Starting the "previous nowMs" at a value like 0 would break if negative times are allowed.
- very large nowMs (`windowMs = 1000, maxAttempts = 2`): `tryAttempt(Long.MAX_VALUE)` three times → `true`, `true`, `false`, because large times must work the same as small ones.
- overflow in the expiry check (`windowMs = Long.MAX_VALUE, maxAttempts = 1`): `tryAttempt(-2)`, `tryAttempt(-1)` → `true`, `false`, because the attempt at -2 is only 1 ms old. Computing `nowMs - windowMs` directly overflows to a large positive number and would wrongly say `true`.
- queue size stays bounded (`windowMs = 1000, maxAttempts = 3`): many calls with the same `nowMs` → the queue never holds more than 3 attempts, because rejected attempts are not recorded.

**Time and space complexity** (after coding; give a reason for time AND for space):
- time of one `tryAttempt` call, averaged over many calls: O(1) amortized (one single call can take O(maxAttempts) in the worst case) — why: apart from the `while` loop, everything in the call is O(1): the time check, `size()`, `peekFirst()`, `addLast()` and `pollFirst()` on `ArrayDeque`. The loop can remove several expired attempts in one call, but each attempt is added to the queue exactly once (only when a call is accepted) and removed at most once. So over n calls there are at most n removals in total, and the total work is O(n). Spread over n calls, that is O(1) per call.
- extra space: O(maxAttempts) — why (what is the largest number of elements the queue can hold?): the queue holds at most `maxAttempts` elements. A new attempt is added only when `attempts.size() < maxAttempts`, and rejected attempts are never recorded, so the queue cannot grow past `maxAttempts` no matter how many calls are made. Besides the queue, the class keeps only a few fixed fields (`windowMs`, `maxAttempts`, `lastNowMs`, `hasPrevious`), which take O(1) space.

## Part 2 — AI-code review (after Part 1 passes)

The agent will add `AiLoginRateLimiter.java`, a version labeled "AI-generated".
Decide: accept or reject? For each defect, give a concrete failing input, the fix, and why.

Write each defect as: `line N: what is wrong → failing input (config + calls → expected vs actual) → fix, because ...`
Also say which kind it is: correctness, security, or performance.

**Decision (accept / reject):** Reject. The README example (`window 1000, max 3`: `0, 100, 200, 300, 1000`) should give `T, T, T, F, T`; this code gives `T, T, T, F, F`.

**Defects:** (learner's answer, pasted in chat on 2026-12-07)
- line 15–18: no parameter check → `new AiLoginRateLimiter(0, 3)` should throw `IllegalArgumentException`, but creates the object → add `if (windowMs <= 0 || maxAttempts <= 0) throw new IllegalArgumentException()`, because the rules require it. Correctness.
- line 27: `<` instead of `<=` → `window 1000, max 1`: `0, 1000` should give `T, T`, code gives `T, F` → use `<=`, because an attempt expires when `t <= nowMs - windowMs`. Correctness.
- line 27: `nowMs - windowMs` can overflow → `window Long.MAX_VALUE, max 1`: `-3, -2` should give `T, F`, code gives `T, T` → compare `age = nowMs - t` with `windowMs`, because that does not overflow (only happens with negative `nowMs`). Correctness.
- line 32–33: records the attempt before checking, so rejected attempts count → `window 1000, max 1`: `0, 500, 1500` should give `T, F, T`, code gives `T, F, F` → `add` only when `size() < maxAttempts`, because rejected attempts must not be recorded. Correctness + security: spamming locks the real owner out, and the list grows without limit (`OutOfMemoryError` risk).
- line 12, 28: `ArrayList.remove(0)` is O(n) → `window 1000, max 3`: call `0` one million times, then `2000`: should return almost at once, code does about 5×10¹¹ operations → use `ArrayDeque` with `pollFirst()`, because it is O(1). Performance.

## Run

```bash
cd exercises/week2/queue
javac -d build *.java
java -cp build queue.RateLimitCheck
```
Paste the output into the chat.
