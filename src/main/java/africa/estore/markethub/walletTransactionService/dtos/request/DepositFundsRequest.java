package africa.estore.markethub.walletTransactionService.dtos.request;

import africa.estore.markethub.walletService.data.models.Wallet;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;


@Data
@AllArgsConstructor
public class DepositFundsRequest {

    private String accountNumber;
    private BigDecimal deposit = BigDecimal.ZERO;

}
