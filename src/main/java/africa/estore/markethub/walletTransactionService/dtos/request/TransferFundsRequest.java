package africa.estore.markethub.walletTransactionService.dtos.request;


import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class TransferFundsRequest {

    public String SourceAccountNumber;
    public String DestinationAccountNumber;
    public BigDecimal amount;
}
