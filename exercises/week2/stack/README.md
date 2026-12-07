# Week 2 — Task 4: Validate brackets in a fee formula (stack)

## Business context

CareerBank lets an admin type a fee formula, for example `{fee: [rate * (amount + 1)]}`.
Before the formula is saved, the system must reject formulas whose brackets do not match,
because a broken formula would fail later, when a real fee is calculated.

## Rules

- Bracket types: `()`, `[]`, `{}`. Every other character is ignored.
- Each closing bracket must match the MOST RECENT opening bracket that is still open.
- At the end, no opening bracket may be left open.
- Return `true` if the brackets are balanced, `false` otherwise.
- `null` → throw `IllegalArgumentException`.
- Empty string, or a formula with no brackets → `true` (nothing is broken).

Examples:
- `(amount)` → `true`
- `(amount]` → `false`

## What to write

Class `FormulaValidator` in package `stack`, with one method:
`static boolean isBalanced(String formula)`

Use `Deque<Character>` with `ArrayDeque` as the stack (`push`, `pop`, `peek`, `isEmpty`).
Do not use `java.util.Stack` (old class; the Java docs recommend `Deque`).

## Before coding (fill each case yourself)

The case names are given. For each one, write a concrete input and the expected result:
`name: input → expected result, because ...`
Do not open `BracketCheck.java` before this section is done.

**Edge cases:**
- null: `null` → throw `IllegalArgumentException`, because the rules say so.
- empty string: `""` → `true`, because there is no bracket to break.
- no brackets at all: `"amount * rate"` → `true`, because every non-bracket character is ignored.
- nested, all three types: `"{fee: [rate * (amount + 1)]}"` → `true`, because each closing bracket matches the most recent open one.
- wrong type of closing bracket: `"(amount]"` → `false`, because `]` does not match the open `(`.
- crossed order: `"([amount)]"` → `false`, because when `)` arrives the most recent open bracket is `[`, not `(`. Counting brackets alone would wrongly say `true`.
- closing bracket comes first: `")amount("` → `false`, because when `)` arrives there is nothing open to match.
- an opening bracket is left at the end: `"(amount"` → `false`, because `(` is still open when the formula ends.
- one extra closing bracket at the end: `"(amount))"` → `false`, because the second `)` has nothing open to match.

**Time and space complexity** (after coding; give a reason for time AND for space):
- time: On — why: Vì có 1 vòng lặp 
- extra space: On — why: Trong trường hợp xấu nhất chuỗi không có dấu đóng nào

## Run

```bash
cd exercises/week2/stack
javac -d build *.java
java -cp build stack.BracketCheck
```
Paste the output into the chat.
