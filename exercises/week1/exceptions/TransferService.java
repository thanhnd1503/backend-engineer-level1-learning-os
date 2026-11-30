package exceptions;

import java.io.IOException;

// Part 3 (review flawed code): written by the agent with planted defects,
// like code an AI assistant might generate. Do not run it yet.
//
// Business rule: transfer money between two accounts.
// - If the balance is not enough, the caller must know WHY it failed
//   (account, balance, amount) so the API can show a clear message.
// - Any failure must NOT be reported as success.
// - The database connection must always be returned (closed).
public class TransferService {

    // Fake database connection (provided, not part of the review)
    static class DbConnection implements AutoCloseable {
        long getBalance(String account) throws IOException {
            return 100;
        }

        void debit(String account, long amount) throws IOException {

        }

        void credit(String account, long amount) throws IOException {
        }

        @Override
        public void close() {
            System.out.println("connection closed");
        }
    }

    public boolean transfer(String from, String to, long amount) {
        try (DbConnection conn = new DbConnection();) {
            long balance = conn.getBalance(from);
            if (amount > balance) {
                throw new InsufficientFundsException(from, balance, amount);
            }
            conn.debit(from, amount);
            conn.credit(to, amount);
            return true;
        } catch (IOException e) {
            throw new IllegalStateException("Transfer failed !! ", e);
        }
    }
}

// Review notes (write here):
// Defect 1: The DbConnection have no close() call
// Defect 2: at line 36 should throw a specific exception (like
// InsufficientFundsException) instead of a generic RuntimeException, so the
// caller can understand the reason for failure.
// Defect 3: catch block returns true even when an exception occurs, which is
// incorrect behavior.
