package africa.estore.markethub.walletService.exceptions;

public class InvalidWalletRequestException extends RuntimeException {
    public InvalidWalletRequestException(String message) {
        super(message);
    }
}
