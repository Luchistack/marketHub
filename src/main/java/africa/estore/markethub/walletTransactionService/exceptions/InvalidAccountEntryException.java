package africa.estore.markethub.walletTransactionService.exceptions;

public class InvalidAccountEntryException extends RuntimeException {
    public InvalidAccountEntryException(String message) {
        super(message);
    }
}
