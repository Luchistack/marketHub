package africa.estore.markethub.walletService.exceptions;

public class IllegalLoginRequest extends RuntimeException {
    public IllegalLoginRequest(String message) {
        super(message);
    }
}
