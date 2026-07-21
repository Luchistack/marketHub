package africa.estore.markethub.walletTransactionService.services;

import africa.estore.markethub.walletService.data.models.Wallet;
import africa.estore.markethub.walletService.data.repositories.WalletRepository;
import africa.estore.markethub.walletTransactionService.data.repositories.WalletTransactionRepository;
import africa.estore.markethub.walletTransactionService.dtos.request.CheckBalanceRequest;
import africa.estore.markethub.walletTransactionService.dtos.request.DepositFundsRequest;
import africa.estore.markethub.walletTransactionService.dtos.request.TransferFundsRequest;
import africa.estore.markethub.walletTransactionService.dtos.request.withdrawRequest;
import africa.estore.markethub.walletTransactionService.dtos.response.CheckBalanceResponse;
import africa.estore.markethub.walletTransactionService.dtos.response.DepositFundResponse;

import africa.estore.markethub.walletTransactionService.dtos.response.TransferFundsResponse;
import africa.estore.markethub.walletTransactionService.dtos.response.WithdrawResponse;
import africa.estore.markethub.walletTransactionService.exceptions.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;


@Service
public class WalletTransactionServiceImpl  implements WalletTransactionService {

    private final WalletTransactionRepository walletTransactionRepository;
    private final WalletRepository walletRepository;

    public WalletTransactionServiceImpl(WalletTransactionRepository walletTransactionRepository, WalletRepository walletRepository) {
        this.walletTransactionRepository = walletTransactionRepository;
        this.walletRepository = walletRepository;
    }

    @Override
    public TransferFundsResponse transfer(TransferFundsRequest request) {
        if (request == null || request.getSourceAccountNumber() == null || request.getDestinationAccountNumber() == null) {
            throw new IllegalArgumentException("Source and destination accounts must be provided");
        }

        if (request.getSourceAccountNumber().equals(request.getDestinationAccountNumber())) {
            throw new IllegalArgumentException("Cannot transfer funds to the same account");
        }

        if (request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Transfer amount must be greater than zero");
        }

        Wallet sourceWallet = walletRepository.findById(request.getSourceAccountNumber())
                .orElseThrow(() -> new RuntimeException("Source wallet not found"));

        Wallet destinationWallet = walletRepository.findById(request.getDestinationAccountNumber())
                .orElseThrow(() -> new RuntimeException("Destination wallet not found"));


        if (sourceWallet.getBalanceKobo().compareTo(request.getAmount()) < 0) {
            throw new IllegalStateException("Insufficient funds for transfer");
        }

        sourceWallet.setBalanceKobo(sourceWallet.getBalanceKobo().subtract(request.getAmount()));
        destinationWallet.setBalanceKobo(destinationWallet.getBalanceKobo().add(request.getAmount()));

        walletRepository.save(sourceWallet);
        walletRepository.save(destinationWallet);

        TransferFundsResponse response = new TransferFundsResponse();
        response.setMessage("Transfer successful");
        return response;
    }

    @Override
    public DepositFundResponse deposit(DepositFundsRequest request) {
        if (request == null || request.getAccountNumber() == null || request.getAccountNumber().isBlank()) {
            throw new InvalidAccountEntryException("Account number cannot be null or empty");
        }

        if (request.getDeposit() == null || request.getDeposit().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Deposit amount must be greater than zero");
        }

        Wallet wallet = walletRepository.findById(request.getAccountNumber())
                .orElseThrow(() -> new WalletNotFoundException("Wallet does not exsit"));

        wallet.setBalanceKobo(wallet.getBalanceKobo().add(request.getDeposit()));
        walletRepository.save(wallet);

        DepositFundResponse response = new DepositFundResponse();
        response.setMessage("Deposit successful");
        return response;
    }

    @Override
    public CheckBalanceResponse checkBalance(CheckBalanceRequest request) {
        if (request == null || request.getAccountNumber() == null) {
            throw new InvalidAccountEntryException("Account number is required");
        }

        Wallet wallet = walletRepository.findById(request.getAccountNumber())
                .orElseThrow(() -> new WalletNotFoundException("Wallet not found"));

        CheckBalanceResponse response = new CheckBalanceResponse();
        response.setBalance(wallet.getBalanceKobo());
        return response;
    }


    @Override
    public WithdrawResponse withdraw(withdrawRequest request) {

        if (request == null || request.getAccountNumber() == null) {
            throw new InvalidWitdrawalException("Invalid withdrawal request");
        }

        if (request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be greater than zero");
        }

        Wallet wallet = walletRepository.findById(request.getAccountNumber())
                .orElseThrow(() -> new WalletNotFoundException("Wallet not found"));

        if (wallet.getBalanceKobo().compareTo(request.getAmount()) < 0) {
            throw new InsufficientBalanceException("Insufficient funds");
        }

        wallet.setBalanceKobo(wallet.getBalanceKobo().subtract(request.getAmount()));
        walletRepository.save(wallet);

        WithdrawResponse response = new WithdrawResponse();
        response.setMessage("Withdrawal successful");
        return response;
    }


}