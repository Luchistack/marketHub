package africa.estore.markethub.walletService.exceptions;

public class WalletAlreadyExistException extends RuntimeException {
    public WalletAlreadyExistException(String message) {
        super(message);
    }
}
