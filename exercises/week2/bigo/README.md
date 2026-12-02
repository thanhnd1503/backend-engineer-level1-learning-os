# Week 2 — Task 1: Duplicate transaction IDs (Big-O)

## Business context

A payment gateway sometimes sends the same transaction twice. Before processing a batch,
the system must find the FIRST repeated transaction ID, so the payment is not charged twice.

"First repeated" means: read the IDs from left to right; return the first ID that you see
for the second time.

- `["T1", "T2", "T3"]` → `null` (no duplicate)
- `["T1", "T2", "T1"]` → `"T1"`
- `["T1", "T2", "T2", "T1"]` → `"T2"` (at index 2, T2 is seen for the second time; T1 is seen again only at index 3)

## What to write

Class `DuplicateFinder` in package `bigo`, with two static methods:

1. `static String findFirstDuplicateSlow(String[] ids)` — use only nested loops, no collections.
2. `static String findFirstDuplicateFast(String[] ids)` — use a collection from Week 1.

Both methods:
- return the first repeated ID, or `null` if there is none;
- throw `IllegalArgumentException` if `ids` is `null`.

## Before coding (write here first)

**Edge cases** (list inputs that could break the code):
(Worked example written by the agent at the learner's request; next task the learner writes them.)

- Input null: `null` → throw `IllegalArgumentException`.
- Input empty: `[]` → `null`.
- One element: `["T1"]` → `null`.
- No duplicate: `["T1", "T2", "T3"]` → `null`.
- Several duplicates: `["T1", "T2", "T2", "T1"]` → `"T2"`, because T2 is seen for the second time first (index 2), before T1 repeats (index 3).
- Duplicate at the very end: `["T1", "T2", "T3", "T1"]` → `"T1"`, so the loop must reach the last element.
- Same content, different objects: `[new String("T9"), "T8", new String("T9")]` → `"T9"`, so compare with `equals`, not `==`.

**Time and space complexity** (fill after coding):
- Slow: time O(n2), extra space O(1) — why:Because it uses two nested loops.
- Fast: time O(n), extra space O(n) — why:Because it iterates through the list once, which is O(n), and each HashSet operation is O(1), the overall time complexity is O(n).

## Run

```bash
cd exercises/week2/bigo
javac -d build *.java
java -cp build bigo.DuplicateCheck
```
Paste the output into the chat.
