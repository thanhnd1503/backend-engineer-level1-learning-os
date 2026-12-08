# Week 2 — Task 6: Find transactions in a time range (sorting + binary search)

## Business context

A customer opens the statement page and asks: "how many transactions did I make between
`from` and `to`?" The account has many transactions, and the page sends this question many
times (one per day, week, or month shown). The transaction times are sorted once, when the
statement is loaded; after that, every question must be answered quickly with binary search.

## Rules

`sortedTimes` holds transaction times in milliseconds, sorted ascending; duplicates are possible.
The methods trust that the array is sorted (checking it would cost O(n) per call).
The methods must NOT change the array.

1. `static int firstAtOrAfter(long[] sortedTimes, long from)`
   - Returns the index of the FIRST element `>= from`.
   - If no element is `>= from`, returns `sortedTimes.length`.
   - `sortedTimes` is `null` → throw `IllegalArgumentException`.
   - Must use binary search (O(log n)), not a loop over all elements.
2. `static int countInRange(long[] sortedTimes, long from, long to)`
   - Counts the elements with `from <= time < to` (`from` included, `to` excluded).
   - `sortedTimes` is `null`, or `from > to` → throw `IllegalArgumentException`.
   - `from == to` → `0` (empty range).
   - Hint: it can be written with two calls to `firstAtOrAfter`.

Example: `sortedTimes = [100, 200, 200, 200, 300, 500]`
- `firstAtOrAfter(..., 200)` → `1` (the first 200, not any 200)
- `firstAtOrAfter(..., 250)` → `4` (300 is the first element `>= 250`)
- `firstAtOrAfter(..., 900)` → `6` (no element is `>= 900`)
- `countInRange(..., 200, 300)` → `3` (the three 200s; 300 is excluded)

## What to write

Class `StatementSearch` in package `search`, with the two static methods above.

## Before coding (name AND fill the cases yourself)

Read each rule and ask: which input could break it?
Write each case as: `name: input → expected result, because ...`
Do not open `SearchCheck.java` before this section is done.

**Edge cases:**

`A = [100, 200, 200, 200, 300, 500]`

*firstAtOrAfter*
- null: `firstAtOrAfter(null, 100)` → throw `IllegalArgumentException`, because the rules say so.
- empty array: `firstAtOrAfter([], 100)` → `0`, because it returns `length`.
- from below all: `firstAtOrAfter(A, 50)` → `0`, because the first element already qualifies.
- from above all: `firstAtOrAfter(A, 900)` → `6`, because no element is `>= 900`.
- from equals last: `firstAtOrAfter(A, 500)` → `5`, because `>=` includes equality.
- from in a gap: `firstAtOrAfter(A, 250)` → `4`, because 300 is the first element `>= 250`.
- duplicates: `firstAtOrAfter(A, 200)` → `1`, because it must return the FIRST 200. Stopping at any `arr[mid] == from` would wrongly give 2 or 3.
- all equal: `firstAtOrAfter([7, 7, 7], 7)` → `0`, because the search must reach the left boundary.
- extreme value: `firstAtOrAfter([Long.MAX_VALUE], Long.MAX_VALUE)` → `0`, because values must be compared directly, not subtracted.

*countInRange*
- null: `countInRange(null, 100, 200)` → throw `IllegalArgumentException`, because the rules say so.
- from > to: `countInRange(A, 300, 200)` → throw `IllegalArgumentException`, because the range is invalid.
- from == to: `countInRange(A, 200, 200)` → `0`, because the range is empty even though 200 exists.
- empty array: `countInRange([], 0, 100)` → `0`, because there is nothing to count.
- to excluded: `countInRange(A, 100, 200)` → `1`, because the 200s are excluded.
- from included: `countInRange(A, 200, 201)` → `3`, because all three 200s count.
- whole array: `countInRange(A, 100, 501)` → `6`, because every element is inside.
- range in a gap: `countInRange(A, 201, 299)` → `0`, because no element lies there.
- array unchanged: after any call, `A` stays the same, because the methods must not modify it.

**Time and space complexity** (after coding; give a reason for time AND for space):
- `firstAtOrAfter`: time O(log n) — why: each loop iteration halves the range `[lo, hi)`, so it stops after about log₂(n) iterations. extra space O(1) — why: it only uses a few `int` variables (`lo`, `hi`, `mid`) and does not copy the array.
- `countInRange`: time O(log n) — why: it does two O(1) checks and calls `firstAtOrAfter` twice, so 2 × O(log n) = O(log n). extra space O(1) — why: it only stores the two returned indexes, no copy of the array.
- Sorting once with `Arrays.sort` and then answering q questions: total time O(n log n + q log n) — why: sorting `n` times costs O(n log n) and is done only once; after that each of the q questions costs O(log n). Without sorting, each question would need a full scan, costing O(q × n) in total.

## Part 2 — AI-code review (after Part 1 passes)

The agent will add `AiStatementSearch.java`, a version labeled "AI-generated".
Decide: accept or reject? For each defect, give a concrete failing input, the fix, and why.

Write each defect as: `line N: what is wrong → failing input (call → expected vs actual) → fix, because ...`
Also say which kind it is: correctness, security, or performance.

**Decision (accept / reject):** Reject. `firstAtOrAfter(A, 200)` with `A = [100, 200, 200, 200, 300, 500]` must return `1`; this code returns `3`. It also changes the input array and is slower than O(log n).

**Defects:** (learner's answer, pasted in chat on 2026-12-08)
- line 14: `Arrays.sort(times)` on every search → (a) `firstAtOrAfter(t, 100)` with `t = [300, 100, 200]`: the caller's array must stay unchanged, this code turns it into `[100, 200, 300]`; (b) 1 million elements, `countInRange` called 1000 times: each call should be O(log n) (about 20 steps), this code costs at least O(n) per call (two sorts per `countInRange`) → delete the line, because the rules trust the array is sorted, forbid changing it, and it is sorted once when the statement is loaded. Correctness + performance.
- line 19: `(lo + hi) / 2` can overflow `int` → array with more than about 1.07 billion elements (2³⁰): `lo + hi` exceeds `Integer.MAX_VALUE`, `mid` becomes negative and `ArrayIndexOutOfBoundsException` is thrown → use `lo + (hi - lo) / 2` or `(lo + hi) >>> 1`, because it never overflows. Correctness (only for very large arrays).
- line 20–21: returns as soon as `times[mid] == from` → `firstAtOrAfter(A, 200)`: expected `1`, actual `3`; so `countInRange(A, 200, 300)`: expected `3`, actual `1` (4 − 3) → remove the `==` branch: `if (times[mid] < from) lo = mid + 1; else hi = mid;`, because with duplicates the search must keep going left to find the FIRST one. Correctness.
- line 31–32: no `from > to` check → `countInRange(A, 300, 200)`: expected `IllegalArgumentException`, actual `-1` → add `if (from > to) throw new IllegalArgumentException(...)` before subtracting, because the rules require it and a negative count is meaningless. Correctness.

## Run

```bash
cd exercises/week2/search
javac -d build *.java
java -cp build search.SearchCheck
```
Paste the output into the chat.
