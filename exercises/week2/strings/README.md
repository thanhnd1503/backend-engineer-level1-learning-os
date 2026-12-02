# Week 2 — Task 2: Mask a card number (strings)

## Business context

A statement page and the application logs must never show a full card number.
Only the last 4 digits may be visible; every other digit is replaced with `*`.

- `"1234567890123456"` → `"************3456"`

## Rules

- `null` or empty input → throw `IllegalArgumentException`.
- Any character that is not a digit `0`–`9` → throw `IllegalArgumentException`
  (do not put the input into the exception message: it may be a real card number).
- 4 digits or fewer → return the input unchanged (nothing to hide).
- Otherwise → keep the last 4 digits, replace every other digit with `*`. The length stays the same.

## What to write

Class `CardMasker` in package `strings`, with one method:
`static String mask(String cardNumber)`

## Before coding (write here first, without help)

Write each edge case as: `name: input → expected result, because ...`
Do not open `MaskCheck.java` before this section is done.

**Edge cases:**
- Null => throw IllegalArgumentException
- [] => throw IllegalArgumentException
- not number => throw IllegalArgumentException
- length <= 4 => return 
- length >= 4 => mask all except last 4 number

Model answer (written by the agent at the learner's request, to compare with the list above):
- null: `null` → throw `IllegalArgumentException`, because there is no card number.
- empty: `""` → throw `IllegalArgumentException`, because an empty string is not a card number.
- spaces: `"1234 5678 9012 3456"` → throw `IllegalArgumentException`, because a space is not a digit.
- letter: `"12345678901234X6"` → throw `IllegalArgumentException`, because `X` is not a digit.
- short AND invalid: `"12a4"` → throw `IllegalArgumentException`, because the digit check must run BEFORE the "4 or fewer" shortcut.
- one digit (smallest): `"7"` → `"7"`, because there is nothing to hide.
- boundary, exactly 4: `"1234"` → `"1234"`, because 4 or fewer is returned unchanged.
- boundary, just above 4: `"12345"` → `"*2345"`, because only the first digit is hidden.
- normal: `"1234567890123456"` → `"************3456"`, length stays 16.
- leading zeros: `"0000111122223333"` → `"************3333"`, because `0` is a normal digit (do not convert to a number: leading zeros would be lost).

**Time and space complexity** (fill after coding, with the reason for both):
- time O(n), extra space O(n) — why: I use a single loop through the input of size n, so the time complexity is O(n).

## Run

```bash
cd exercises/week2/strings
javac -d build *.java
java -cp build strings.MaskCheck
```
Paste the output into the chat.
