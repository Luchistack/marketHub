package africa.estore.markethub.walletService.services;

import africa.estore.markethub.walletService.data.models.Wallet;
import africa.estore.markethub.walletService.data.repositories.WalletRepository;
import africa.estore.markethub.walletService.dtos.request.CreateWalletRequest;
import africa.estore.markethub.walletService.dtos.request.DeleteWalletRequest;
import africa.estore.markethub.walletService.dtos.request.LoginWalletRequest;
import africa.estore.markethub.walletService.dtos.request.UpdateWalletRequest;
import africa.estore.markethub.walletService.dtos.response.CreateWalletResponse;
import africa.estore.markethub.walletService.dtos.response.DeleteWalletResponse;
import africa.estore.markethub.walletService.dtos.response.LoginWalletResponse;
import africa.estore.markethub.walletService.dtos.response.UpdateWalletResponse;

import org.hibernate.service.spi.InjectService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class WalletServiceImpl implements WalletService {


    private WalletRepository walletRepository;
    private final ModelMapper modelMapper;

    @Override
    public CreateWalletResponse CreateWallet(CreateWalletRequest request) {

        Wallet wallet = new Wallet();

        wallet.setWalletId(request.getAddress());
        modelMapper.map(wallet);
//
//        ModelMapper modelMapper = new ModelMapper();
//        Wallet wallet = modelMapper.map(request, Wallet.class);
//        wallet = walletRepository.save(wallet);
//        return modelMapper.map(wallet, CreateWalletResponse.class);
    }

    @Override
    public UpdateWalletResponse updateWallet(UpdateWalletRequest request) {

        ModelMapper modelMapper = new ModelMapper();
        Wallet wallet = modelMapper.map(request, Wallet.class);
        wallet = walletRepository.save(wallet);
        return modelMapper.map(wallet, UpdateWalletResponse.class);
    }

    @Override
    public LoginWalletResponse loginWallet(LoginWalletRequest request) {
    return null;
    }

    @Override
    public DeleteWalletResponse deleteWallet(DeleteWalletRequest request) {
        return null;
    }


}
