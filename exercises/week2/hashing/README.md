# Week 2 — Task 3: Two payments that match an invoice (HashMap)

## Business context

A customer paid an invoice in two separate transfers. Given the list of incoming payment
amounts and the invoice total, find the two payments that add up exactly to the total,
so the invoice can be marked as paid.

## Rules

- Return the positions (indexes) of the two payments as `int[] {i, j}` with `i < j`.
- The two payments must be at two DIFFERENT positions (one payment cannot be used twice).
- If several pairs match: read left to right, take the first position `j` that completes a pair;
  if several earlier payments `i` fit with that `j`, take the smallest `i`.
- No matching pair → return `null`.
- `amounts` is `null` → throw `IllegalArgumentException`.
- Amounts can be negative (refunds) or zero.

Example: amounts `[300, 700, 200, 500]`, total `1000` → `{0, 1}` (300 + 700).

## What to write

Class `PairFinder` in package `hashing`, with two static methods:
1. `static int[] findPairSlow(long[] amounts, long total)` — nested loops, no collections.
2. `static int[] findPairFast(long[] amounts, long total)` — one pass with a `HashMap`.

## Before coding (write here first, without a model)

Write each edge case as: `name: input → expected result, because ...`
Use concrete inputs. For each rule, think about the case that could break it.
Do not open `PairCheck.java` before this section is done.

**Edge cases:**
- null : `null` → throw `IllegalArgumentException`.
- negative number : `-100` -> throw `IllegalArgumentException`
- String : `213a3434` -> throw `IllegalArgumentException`
- No result : `[1,2,3,4]` and then `total` : 10 => return null 

Model answer (written by the agent at the learner's request; one or more cases per rule):
- null: `null` → throw `IllegalArgumentException`.
- empty: `[]`, total 1000 → `null`, because there is no pair.
- one payment: `[500]`, total 1000 → `null`, because 500 + 500 would use the same payment twice.
- same payment twice: `[500, 100]`, total 1000 → `null`, because only ONE payment of 500 exists.
- two equal payments: `[500, 100, 500]`, total 1000 → `{0, 2}`, because these are two different positions.
- no pair: `[1, 2, 3, 4]`, total 10 → `null`, because the largest pair is 3 + 4 = 7.
- pair at the very end: `[100, 200, 300, 900]`, total 1200 → `{2, 3}`, so the loop must reach the last element.
- several pairs, first completing j wins: `[300, 700, 200, 500, 700]`, total 1000 → `{0, 1}`, because j = 1 completes a pair first.
- several i for the same j, smallest i wins: `[300, 300, 700]`, total 1000 → `{0, 2}`, because index 0 comes before index 1.
- refund (negative) is valid: `[-200, 1200]`, total 1000 → `{0, 1}`, because -200 + 1200 = 1000.
- zero is valid: `[0, 1000]`, total 1000 → `{0, 1}`.
- not an edge case: a String input cannot happen, because the parameter type `long[]` is checked by javac.

**Time and space complexity** (after coding; give a reason for time AND for space):
- Slow: time O(n²), extra space O(1) — why: two nested loops compare every pair.
  It only uses a few variables, no extra data structure.
- Fast: time O(n), extra space O(n) — why: one loop, and each HashMap lookup is O(1).
  The HashMap can store up to n amounts.

## Run

```bash
cd exercises/week2/hashing
javac -d build *.java
java -cp build hashing.PairCheck
```
Paste the output into the chat.
