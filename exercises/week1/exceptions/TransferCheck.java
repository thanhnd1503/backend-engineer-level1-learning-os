package exceptions;

// Verification for the fixed TransferService (provided by the agent).
// The fake balance is always 100. Write predictions BEFORE running.
public class TransferCheck {
    public static void main(String[] args) {
        TransferService service = new TransferService();

        System.out.println("--- (A) transfer 50");
        System.out.println("result: " + service.transfer("001", "002", 50));

        System.out.println("--- (B) transfer 500");
        try {
            System.out.println("result: " + service.transfer("001", "002", 500));
        } catch (InsufficientFundsException e) {
            System.out.println("API message: " + e.getMessage());
        }
    }
}

// Predictions (write the printed lines in order, before running):
// (A)
// --- (A) transfer 50
// result: true
// (B)
// --- (B) transfer 500
// API message: Account 001 has 100, cannot withdraw 500
