package africa.estore.markethub.walletService.dtos.request;

import africa.estore.markethub.walletService.data.models.Wallet;
import lombok.Data;

@Data
public class DeleteWalletRequest {
    private Wallet walletId;
}
