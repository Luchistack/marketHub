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

import africa.estore.markethub.walletService.exceptions.*;
import africa.estore.markethub.walletTransactionService.exceptions.WalletNotFoundException;
import org.hibernate.service.spi.InjectService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class WalletServiceImpl implements WalletService {


    private final WalletRepository walletRepository;
    private final ModelMapper modelMapper;

    public WalletServiceImpl(WalletRepository walletRepository, ModelMapper modelMapper) {
        this.walletRepository = walletRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public CreateWalletResponse CreateWallet(CreateWalletRequest request) {

        if(request == null){
            throw new IllegalArgumentException("Create wallet request cannot be empty");
        }

        if(request.getEmail() == null || request.getEmail().isBlank()){
            throw new InvalidEmailEntry("Email cannot be empty");
        }

        if(walletRepository.existsById(request.getAddress())) {
            throw new WalletAlreadyExistException("Wallet with this address already exist");
        }

        Wallet wallet = modelMapper.map(request, Wallet.class);
        wallet.setWalletId(request.getAddress());

        wallet = walletRepository.save(wallet);

        CreateWalletResponse response = modelMapper.map(wallet, CreateWalletResponse.class);
        response.setMessage("Account created successfully");
        response.setEmail(request.getEmail());

        return response;
    }

    @Override
    public LoginWalletResponse loginWallet(LoginWalletRequest request) {

        if(request == null || request.getEmail() == null || request.getEmail().isBlank()){
            throw new  IllegalLoginRequest("Email and password must be provided");
        }

        if(request.getPassword() == null || request.getPassword().isBlank()){
            throw new IllegalLoginRequest("Password cannot be empty");
        }

        Wallet wallet = walletRepository.findByEmail(request.getEmail())
                .orElseThrow(()-> new WalletNotFoundException("Wallet not found with this email"));

        if(!wallet.getPassword().equals(request.getPassword())){
            throw new InvalidPasswordException("Invalid password");
        }

        LoginWalletResponse response = new LoginWalletResponse();
        response.setMessage("Login Successful");
        response.setEmail(wallet.getEmail());

        return response;
    }

    @Override
    public DeleteWalletResponse deleteWallet(DeleteWalletRequest request) {

        if(request == null || request.getWalletId() == null || request.getWalletId().isBlank()){
            throw new InvalidDetailEntry("Wallet id must be provide for deletion");
        }

        Wallet wallet = walletRepository.findById(request.getWalletId())
                .orElseThrow(()-> new WalletNotFoundException("Wallet does not exist"));

        walletRepository.delete(wallet);

        DeleteWalletResponse response = new DeleteWalletResponse();
        response.setMessage("Wallet deleted successfully");

          return response;
    }

    @Override
    public UpdateWalletResponse updateWallet(UpdateWalletRequest request) {
       if (request == null || request.getEmail() == null){
           throw new IllegalUpdateRequest("Update request cannot be null");
       }
       Wallet wallet = modelMapper.map(request, Wallet.class);
       wallet = walletRepository.save(wallet);

       UpdateWalletResponse response = modelMapper.map(wallet, UpdateWalletResponse.class);
       response.setMessage("Account updated successfully");
        return response;
    }
}