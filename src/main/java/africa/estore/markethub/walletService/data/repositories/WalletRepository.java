package africa.estore.markethub.walletService.data.repositories;

import africa.estore.markethub.walletService.data.models.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WalletRepository extends JpaRepository<Wallet, String> {
    Optional<Wallet> findByEmail(String email);
}
