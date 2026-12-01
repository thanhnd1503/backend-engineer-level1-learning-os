# Week 1 Gate — timed coding task

- Time limit: 75 minutes. Write the start and end time at the bottom of this file.
- Rules: no hints, no AI tools, no copying from earlier exercise files. Official Java documentation is allowed.
- Package: `gate`. Put all your files in this folder.
- Provided (do not edit): `FakeFileReader.java`, `GateCheck.java`.
- Done when: `javac -Xlint:unchecked -d build *.java` prints no warning, and `java -cp build gate.GateCheck` prints `SCORE: 14/14`.

## Business context

A small bank keeps transactions in a text file, one per line: `accountNumber,type,amount`
(for example `001,WITHDRAW,2000000`). Type is `DEPOSIT` or `WITHDRAW`. Amounts are in VND (`long`).

## What to write (exact names and signatures — GateCheck depends on them)

### 1. `InsufficientFundsException`
- Unchecked exception.
- Constructor: `InsufficientFundsException(String accountNumber, long balance, long amount)`.
- The message must contain the account number, the balance, and the amount.

### 2. `Account` — immutable
- Constructor: `Account(String accountNumber, long balance)`.
- Getters: `getAccountNumber()`, `getBalance()`.
- `Account withdraw(long amount)`:
  - `amount <= 0` → throw `IllegalArgumentException`;
  - `amount > balance` → throw `InsufficientFundsException`;
  - otherwise return the account after the withdrawal. The original `Account` must not change.
- No one may subclass `Account` or change its fields after creation.

### 3. `Transaction`
- `record Transaction(String accountNumber, String type, long amount)`.

### 4. `Result<T>` — generic response for the API layer
- Constructor: `Result(boolean success, T data, String error)`.
- Getters: `isSuccess()`, `getData()` (returns `T`), `getError()`.

### 5. `StatementService`
- `List<Transaction> load(FakeFileReader reader)`
  - Read all lines with `reader.readLines()` and turn each line into a `Transaction`
    (`line.split(",")` and `Long.parseLong(...)` help).
  - The reader must be closed in every case, success or failure.
  - If reading fails with `IOException`, throw `IllegalStateException` and keep the original exception as the cause.
- `List<Transaction> transactionsOf(List<Transaction> all, String accountNumber)`
  - All transactions of one account. `accountNumber` comes from an HTTP request (a new String object).
- `long totalWithdrawn(List<Transaction> txs, String accountNumber)`
  - Total MONEY withdrawn by one account.
- `List<String> suspiciousAccounts(List<Transaction> txs)`
  - Account numbers with at least one WITHDRAW above 10,000,000. Each account appears once, in first-seen order.
- `Result<Long> balanceOf(Map<String, Long> balances, String accountNumber)`
  - Found → success `true`, data = balance, error `null`.
  - Not found → success `false`, data `null`, error `"Account not found: " + accountNumber`.
  - A missing account must never cause a `NullPointerException`.

Use streams where they make the code clearer; use a loop where it is clearer.

## 6. Short explanation (write your answers here, 2–4 sentences each, own words)

**(a)** You put `Transaction("001", "WITHDRAW", 500)` into a `HashSet`, then check `contains` with a different object that has the same values. What is the result, and why? What would happen with a normal class that does not override `equals`/`hashCode`?

Answer:
- result : true , because Transaction is record , so this already overide hashCode and equals
- Its will use `equals`/`hashCode` default 

**(b)** In `Account.withdraw`, what happens on the heap to the old `Account` object when the caller writes `acc = acc.withdraw(300);` and nothing else refers to the old object?

Answer:
- acc will change the link to new object was create in HEAP then old object will be clean by garbage collection
## Time
- Start: 14:30 
- End: 15:08
