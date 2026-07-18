package africa.estore.markethub.walletService.data.repositories;

import africa.estore.markethub.walletService.data.models.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WalletRepository extends JpaRepository<Wallet, String> {
}
