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
-

**Part B:**
-

## (3) Complexity — after coding (time AND space, each with a reason)

- Part A: time ... — why:  extra space ... — why:
- Part B: time ... — why:  extra space ... — why:

## Run

```bash
cd exercises/week2/gate
javac -d build *.java
java -cp build gate2.GateCheck
```

## Time

- Start:
- End:
