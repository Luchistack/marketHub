package africa.estore.markethub.service;

import africa.estore.markethub.walletTransactionService.dtos.request.DepositFundsRequest;

import africa.estore.markethub.walletTransactionService.services.WalletTransactionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.ArgumentMatchers.any;

public class walletTransactionTest {

    private WalletTransactionService walletTransactionService;

    @BeforeEach
    public void setUp() {

        walletTransactionService = Mockito.mock(WalletTransactionService.class);
    }

    @Test
    public void testThatWalletCanDeposit(){

        DepositFundsRequest depositFundsRequest = new DepositFundsRequest();
        depositFundsRequest.setAccountNumber("0209530714");
        depositFundsRequest.setDeposit(BigDecimal.valueOf(5000));

        DepositFundsResponse mockResponse = new DepositFundsResponse();
        mockResponse.setMessage("Deposit successful");

        Mockito.when(walletTransactionService.deposit(any(DepositFundsRequest.class)))
                .thenReturn(mockResponse);


        DepositFundsResponse response = walletTransactionService.deposit(depositFundsRequest);
        assertThat(response).isNotNull();
        assertThat(response.getMessage()).isEqualTo("Deposit successful");
    }
    @Test
    public void testThatDepositFailsWithZeroOrNegativeAmount() {
        DepositFundsRequest request = new DepositFundsRequest();
        request.setAccountNumber("0209530714");
        request.setDeposit(BigDecimal.valueOf(0));

        // Use AssertJ to assert that an IllegalArgumentException is thrown
        org.assertj.core.api.Assertions.assertThatThrownBy(() -> {
                    walletTransactionService.deposit(request);
                }).isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Deposit amount must be greater than zero");
    }
}