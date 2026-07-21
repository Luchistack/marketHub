package africa.estore.markethub.walletTransactionService.services;


import africa.estore.markethub.walletTransactionService.dtos.request.CheckBalanceRequest;

import africa.estore.markethub.walletTransactionService.dtos.request.DepositFundsRequest;
import africa.estore.markethub.walletTransactionService.dtos.request.TransferFundsRequest;
import africa.estore.markethub.walletTransactionService.dtos.request.withdrawRequest;
import africa.estore.markethub.walletTransactionService.dtos.response.CheckBalanceResponse;
import africa.estore.markethub.walletTransactionService.dtos.response.DepositFundResponse;
import africa.estore.markethub.walletTransactionService.dtos.response.TransferFundsResponse;
import africa.estore.markethub.walletTransactionService.dtos.response.WithdrawResponse;


public interface WalletTransactionService {
    TransferFundsResponse transfer(TransferFundsRequest request);
     DepositFundResponse deposit(DepositFundsRequest request);
    CheckBalanceResponse checkBalance(CheckBalanceRequest request);
    WithdrawResponse withdraw(withdrawRequest request);
}

