package africa.estore.markethub.walletTransactionService.services;

import africa.estore.markethub.walletTransactionService.dtos.request.CheckBalanceRequest;
import africa.estore.markethub.walletTransactionService.dtos.request.DepositFundsRequest;
import africa.estore.markethub.walletTransactionService.dtos.request.TransferFundsRequest;
import africa.estore.markethub.walletTransactionService.dtos.request.withdrawRequest;
import africa.estore.markethub.walletTransactionService.dtos.response.CheckBalanceResponse;
import africa.estore.markethub.walletTransactionService.dtos.response.DepositFundResponse;

import africa.estore.markethub.walletTransactionService.dtos.response.TranferFundsResponse;
import africa.estore.markethub.walletTransactionService.dtos.response.WithdrawResponse;
import org.springframework.stereotype.Service;


@Service
public class WalletTransactionServiceImpl  implements WalletTransactionService{
    @Override
    public TranferFundsResponse transfer(TransferFundsRequest request) {
        return null;
    }

    @Override
    public DepositFundResponse deposit(DepositFundsRequest request) {
        return null;
    }

    @Override
    public CheckBalanceResponse checkBalance(CheckBalanceRequest request) {
        return null;
    }

    @Override
    public WithdrawResponse withdraw(withdrawRequest request) {
        return null;
    }

//    @Override
//    public TranferFundsResponse transfer(TransferFundsRequest request) {
//        return null;
//    }
//
//    @Override
//    public DepositFundResponse deposit(DepositFundsRequest request) {
//        return null;
//    }
//
//    @Override
//    public CheckBalanceResponse checkBalance(CheckBalanceRequest request) {
//        return null;
//    }
//
//    @Override
//    public WithdrawResponse withdraw(withdrawRequest request) {
//        return null;
//    }
}
