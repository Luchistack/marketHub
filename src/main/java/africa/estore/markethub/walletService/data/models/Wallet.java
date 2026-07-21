package africa.estore.markethub.walletService.data.models;

import africa.estore.markethub.walletTransactionService.data.models.WalletTransaction;


import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class Wallet {

    @NotNull(message = "Cannot be null")
    private String walletId;
    private BigDecimal balanceKobo = BigDecimal.ZERO;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @CreationTimestamp
    private LocalDateTime updatedAt;
    private String password;
    private String email;

//    private List<WalletTransaction> walletTransactions;
}
