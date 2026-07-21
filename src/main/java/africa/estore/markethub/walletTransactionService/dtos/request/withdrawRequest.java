package africa.estore.markethub.walletTransactionService.dtos.request;

import africa.estore.markethub.walletService.data.models.Wallet;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class withdrawRequest {
    public String accountNumber;
    public BigDecimal amount;
}
