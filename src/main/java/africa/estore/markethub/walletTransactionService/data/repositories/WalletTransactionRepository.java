package africa.estore.markethub.walletTransactionService.data.repositories;

import africa.estore.markethub.walletTransactionService.data.models.WalletTransaction;
import org.springframework.data.jpa.repository.JpaRepository;


public interface WalletTransactionRepository extends JpaRepository<WalletTransaction, String> {
}
