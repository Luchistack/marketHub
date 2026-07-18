package africa.estore.markethub.walletService.dtos.request;

import lombok.Data;

@Data
public class LoginWalletRequest {
    private String email;
    private String password;
}
