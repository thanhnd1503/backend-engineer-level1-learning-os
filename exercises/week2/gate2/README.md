# Week 2 Gate — timed task

- Time limit: 75 minutes. Write the start and end time at the bottom of this file.
- Rules: no hints, no AI tools, no notes, no copying from earlier exercise files.
  Official Java documentation is allowed.
- Order: (1) edge cases for both parts, (2) code, (3) complexity. Do not open `GateCheck.java`.
- Package: `gate2`. Put your file in this folder.
- Done when `java -cp build gate2.GateCheck` prints `SCORE: 30/30` and the timing grows about ×2 when n doubles.

## Business context

The card team looks at a customer's card activity.

## What to write

Class `CardActivity` in package `gate2`, with two static methods (exact signatures).

### Part A — `static String firstOneTimeMerchant(String[] merchants)`

`merchants` is the list of merchants of a card's payments, in time order.
Return the FIRST merchant (in input order) that appears EXACTLY ONCE. A rare merchant is a fraud signal.

- No merchant appears exactly once → return `null`.
- `merchants` is `null`, or contains a `null` element → throw `IllegalArgumentException`.
- Names are compared by content and are case-sensitive: `"Grab"` and `"grab"` are different merchants.
- Must run in O(n) time.

Example: `["Grab", "Shopee", "Grab", "Tiki"]` → `"Shopee"`

### Part B — `static long finalBalance(long startBalance, String[] ops)`

A support agent applies operations to a balance and can undo mistakes.
Each operation is one of:
- an amount: a `+` or `-` sign followed by digits only, for example `"+500"` or `"-200"`.
  The amount must be greater than 0. It adds to or subtracts from the balance.
- `"UNDO"` (exact, upper case): cancels the most recent amount operation that has not been undone yet.

Rules:
- Return the balance after all operations. The balance may go negative.
- `ops` is `null`, or contains a `null` element → throw `IllegalArgumentException`.
- `"UNDO"` when there is nothing left to undo → throw `IllegalArgumentException`.
- Any other string (no sign, sign only, zero amount, letters, two signs, empty, lower-case `undo`, ...)
  → throw `IllegalArgumentException`.
- Must run in O(n) time.

Example: start `1000`, ops `["+500", "-200", "UNDO"]` → `1500` (the `-200` is undone).

## (1) Edge cases — write BEFORE coding

Format: `name: input → expected result, because ...`

**Part A:**
- null array: `firstOneTimeMerchant(null)` → throw `IllegalArgumentException`, because the rules say so.
- null element: `["Grab", null, "Tiki"]` → throw `IllegalArgumentException`, because a `null` element is not allowed.
- null element after the answer: `["Shopee", "Grab", "Grab", null]` → throw `IllegalArgumentException`, because the whole array must be checked. Returning `"Shopee"` early would be wrong.
- empty array: `[]` → `null`, because there is no merchant at all.
- single element: `["Grab"]` → `"Grab"`, because it appears exactly once.
- no unique merchant: `["Grab", "Tiki", "Grab", "Tiki"]` → `null`, because every merchant appears twice.
- example from the spec: `["Grab", "Shopee", "Grab", "Tiki"]` → `"Shopee"`, because Shopee and Tiki both appear once and Shopee comes first.
- unique merchant at the end: `["Grab", "Grab", "Tiki"]` → `"Tiki"`, because it is the only one that appears once.
- input order, not map order: `["Zalo", "Apple", "Mango"]` → `"Zalo"`, because the answer follows input order. Iterating a `HashMap` could return another name.
- appears 3 times: `["Grab", "Grab", "Grab", "Tiki"]` → `"Tiki"`, because "exactly once" excludes 3, not only 2.
- case-sensitive: `["Grab", "grab"]` → `"Grab"`, because `"Grab"` and `"grab"` are different merchants.
- compared by content: `["Grab", new String("Grab"), "Tiki"]` → `"Tiki"`, because equal content counts as the same merchant even if the objects differ.
- empty string name: `["", "Grab", "Grab"]` → `""`, because an empty string is a valid, non-null merchant name.
- large input: 1,000,000 names → finishes fast, because the solution must be O(n), not O(n²).


**Part B:**
- null array: `finalBalance(1000, null)` → throw `IllegalArgumentException`, because the rules say so.
- null element: `finalBalance(1000, ["+500", null])` → throw `IllegalArgumentException`, because a `null` element is not allowed.
- empty ops: `finalBalance(1000, [])` → `1000`, because nothing is applied.
- example from the spec: `finalBalance(1000, ["+500", "-200", "UNDO"])` → `1500`, because the `-200` is undone.
- undo twice: `finalBalance(1000, ["+500", "-200", "UNDO", "UNDO"])` → `1000`, because each UNDO cancels the most recent operation not yet undone.
- undo then new op: `finalBalance(1000, ["+500", "UNDO", "-100", "UNDO"])` → `1000`, because the second UNDO cancels `-100`, not `+500` again.
- undo in the middle: `finalBalance(0, ["+100", "+200", "UNDO", "+50"])` → `150`, because only `+200` is cancelled.
- UNDO with nothing to undo: `finalBalance(1000, ["UNDO"])` → throw `IllegalArgumentException`, because there is no operation to cancel.
- more UNDOs than ops: `finalBalance(1000, ["+500", "UNDO", "UNDO"])` → throw `IllegalArgumentException`, because UNDO cannot undo another UNDO.
- balance goes negative: `finalBalance(100, ["-300"])` → `-200`, because a negative balance is allowed.
- leading zeros: `finalBalance(0, ["+007"])` → `7`, because it is a sign followed by digits only, with value greater than 0.
- no sign: `["500"]` → throw `IllegalArgumentException`, because a sign is required. `Long.parseLong` would wrongly accept it.
- sign only: `["+"]`, `["-"]` → throw `IllegalArgumentException`, because there are no digits.
- zero amount: `["+0"]`, `["-000"]` → throw `IllegalArgumentException`, because the amount must be greater than 0.
- two signs: `["+-5"]`, `["++5"]` → throw `IllegalArgumentException`, because only one sign is allowed.
- letters or decimals: `["+5a"]`, `["+5.0"]` → throw `IllegalArgumentException`, because only digits may follow the sign.
- empty string: `[""]` → throw `IllegalArgumentException`, because it is not a valid operation.
- whitespace: `[" +500"]`, `["+500 "]` → throw `IllegalArgumentException`, because spaces are not digits.
- wrong case UNDO: `["+500", "undo"]`, `["+500", "Undo"]` → throw `IllegalArgumentException`, because only the exact `"UNDO"` is accepted.
- non-ASCII digits: `["+٥٠٠"]` → throw `IllegalArgumentException`, because only `0`–`9` count as digits. `Long.parseLong` would wrongly accept it.
- amount too large for long: `["+99999999999999999999"]` → throw `IllegalArgumentException`, because the amount cannot be represented.
- invalid op after valid ones: `finalBalance(1000, ["+500", "abc"])` → throw `IllegalArgumentException`, because any invalid operation fails the whole call.
- large input: 1,000,000 ops → finishes fast, because the solution must be O(n).

## (3) Complexity — after coding (time AND space, each with a reason)

- Part A: time O(n) — why: the array is looped twice, and each `HashMap` get/put is O(1) on average, so it is 2 × O(n) = O(n). extra space O(n) — why: the map stores one entry per distinct merchant, at most n entries.
- Part B: time O(n) — why: each op is handled once; the regex check and `parseLong` only read that short string, and `push`/`pop` on `ArrayDeque` are O(1). extra space O(n) — why: the stack can hold up to n amounts when there is no UNDO.

## Run

```bash
cd exercises/week2/gate
javac -d build *.java
java -cp build gate2.GateCheck
```

## Time

- Start: 08:30 AM 
- End: 09:20 AM
