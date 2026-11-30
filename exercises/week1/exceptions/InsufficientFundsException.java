package exceptions;

public class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(String accountNumber, long balance, long amount) {
        super("Account " + accountNumber + " has " + balance + ", cannot withdraw " + amount);
    }

}
