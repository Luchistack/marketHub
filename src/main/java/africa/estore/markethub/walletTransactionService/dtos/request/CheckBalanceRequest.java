package africa.estore.markethub.walletTransactionService.dtos.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CheckBalanceRequest {
    public String accountNumber;
}
