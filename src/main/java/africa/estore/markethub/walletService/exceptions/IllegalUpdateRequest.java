package africa.estore.markethub.walletService.exceptions;

public class IllegalUpdateRequest extends RuntimeException {
    public IllegalUpdateRequest(String message) {
        super(message);
    }
}
