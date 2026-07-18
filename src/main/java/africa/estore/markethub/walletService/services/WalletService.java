package africa.estore.markethub.walletService.services;


import africa.estore.markethub.walletService.dtos.request.CreateWalletRequest;
import africa.estore.markethub.walletService.dtos.request.DeleteWalletRequest;
import africa.estore.markethub.walletService.dtos.request.LoginWalletRequest;
import africa.estore.markethub.walletService.dtos.request.UpdateWalletRequest;
import africa.estore.markethub.walletService.dtos.response.CreateWalletResponse;
import africa.estore.markethub.walletService.dtos.response.DeleteWalletResponse;
import africa.estore.markethub.walletService.dtos.response.LoginWalletResponse;
import africa.estore.markethub.walletService.dtos.response.UpdateWalletResponse;

public interface WalletService {

    CreateWalletResponse CreateWallet(CreateWalletRequest request);
    LoginWalletResponse loginWallet(LoginWalletRequest request);
    DeleteWalletResponse deleteWallet(DeleteWalletRequest request);
    UpdateWalletResponse updateWallet(UpdateWalletRequest request);


}
