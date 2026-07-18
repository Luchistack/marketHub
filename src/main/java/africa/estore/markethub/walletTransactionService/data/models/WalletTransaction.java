package africa.estore.markethub.walletTransactionService.data.models;

import africa.estore.markethub.walletService.data.models.Wallet;
import africa.estore.markethub.walletService.data.walletEnum.WalletType;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Data
@NoArgsConstructor
public class WalletTransaction {

    private Wallet wallet;
    private WalletType walletType;
    private BigDecimal amountKobo;



}
