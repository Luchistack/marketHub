package africa.estore.markethub.walletService.dtos.request;

import lombok.Data;

@Data
public class UpdateWalletRequest {
    private String email;
    private String phoneNumber;
    private String address;

}
