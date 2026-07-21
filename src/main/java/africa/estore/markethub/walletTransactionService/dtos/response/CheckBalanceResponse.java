package africa.estore.markethub.walletTransactionService.dtos.response;

import africa.estore.markethub.walletService.data.models.Wallet;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CheckBalanceResponse {
    public Wallet wallet;
    private BigDecimal balance = BigDecimal.ZERO;
}
