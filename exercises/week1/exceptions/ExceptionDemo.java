package exceptions;

// Part 2 (read and predict): code provided by the agent.
// Write your predictions for parts (1)-(4) BEFORE running.
public class ExceptionDemo {

    static class InsufficientFundsException extends RuntimeException {
        InsufficientFundsException(String accountNumber, long balance, long amount) {
            super("Account " + accountNumber + " has " + balance + ", cannot withdraw " + amount);
        }
    }

    // A fake resource that prints when it is opened and closed
    static class Connection implements AutoCloseable {
        Connection() {
            System.out.println("open");
        }

        @Override
        public void close() {
            System.out.println("close");
        }
    }

    static void withdraw(String accountNumber, long balance, long amount) {
        if (amount > balance) {
            throw new InsufficientFundsException(accountNumber, balance, amount);
        }
        System.out.println("withdraw ok");
    }

    static void transfer(long amount) {
        try {
            System.out.println("start");
            withdraw("001", 100, amount);
            System.out.println("transfer ok");
        } catch (InsufficientFundsException e) {
            System.out.println("caught: " + e.getMessage());
        } finally {
            System.out.println("log");
        }
        System.out.println("end");
    }

    static void npeCase() {
        try {
            String s = null;
            s.length();
            System.out.println("after length");
        } catch (IllegalArgumentException e) {
            System.out.println("caught IAE");
        } finally {
            System.out.println("finally npe");
        }
        System.out.println("end npe");
    }

    static void resourceCase() {
        try (Connection c = new Connection()) {
            System.out.println("query");
            throw new IllegalStateException("bad data");
        } catch (IllegalStateException e) {
            System.out.println("caught: " + e.getMessage());
        } finally {
            System.out.println("finally resource");
        }
    }

    public static void main(String[] args) {
        System.out.println("--- (1) transfer(50)");
        transfer(50);

        System.out.println("--- (2) transfer(500)");
        transfer(500);

        System.out.println("--- (3) npeCase");
        try {
            npeCase();
        } catch (NullPointerException e) {
            System.out.println("main caught NPE");
        }

        System.out.println("--- (4) resourceCase");
        resourceCase();
    }
}

// Predictions (write the printed lines in order, before running):
// (1)
// ---(1)transfer(50)
// start
// withdraw ok
// transfer ok
// log
// end
// (2)
// --- (2) transfer(500)
// start
// caught: Account 001 has 100, cannot withdraw 500
// log
// end
// (3)
// --- (3) npeCase
// finally npe
// main caught NPE
// (4)
// --- (4) resourceCase
// open
// query
// caught: bad data
// finally resource