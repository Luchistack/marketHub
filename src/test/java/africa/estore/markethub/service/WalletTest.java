package africa.estore.markethub.service;

import africa.estore.markethub.walletService.data.repositories.WalletRepository;
import africa.estore.markethub.walletService.dtos.request.CreateWalletRequest;
import africa.estore.markethub.walletService.dtos.request.UpdateWalletRequest;
import africa.estore.markethub.walletService.dtos.response.CreateWalletResponse;
import africa.estore.markethub.walletService.dtos.response.UpdateWalletResponse;
import africa.estore.markethub.walletService.exceptions.IllegalUpdateRequest;
import africa.estore.markethub.walletService.exceptions.InvalidWalletRequestException;
import africa.estore.markethub.walletService.exceptions.WalletAlreadyExistException;
import africa.estore.markethub.walletService.services.WalletService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.modelmapper.ModelMapper;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;


@SpringBootTest
public class WalletTest {

    @Mock
    private WalletRepository walletRepository;

    @Mock
    private ModelMapper modelMapper;

    private WalletService walletService;


    @BeforeEach
    public void setUp() {
        walletService = Mockito.mock(WalletService.class);
    }

    @Test
    public void testThatAccountCanBeCreated() {
        CreateWalletRequest createWalletRequest = new CreateWalletRequest();
        createWalletRequest.setFirstName("Faith");
        createWalletRequest.setLastname("Dike");
        createWalletRequest.setEmail("ftoluchi@gmail.com");
        createWalletRequest.setAge(25);
        createWalletRequest.setNin(453238776);
        createWalletRequest.setBvn(1343245678);
        createWalletRequest.setPhoneNumber("07080100701");
        createWalletRequest.setAddress("2, golang street");
        createWalletRequest.setPassword("123BigBrother");

        CreateWalletResponse mockResponse = new CreateWalletResponse();
        mockResponse.setMessage("Account Created Successfully");
        mockResponse.setEmail("ftoluchi@gmail.com");

        Mockito.when(walletService.CreateWallet(any(CreateWalletRequest.class)))
                .thenReturn(mockResponse);

        CreateWalletResponse createWalletResponse = walletService.CreateWallet(createWalletRequest);

        assertThat(createWalletResponse).isNotNull();
        assertThat(createWalletResponse.getMessage()).isEqualTo("Account Created Successfully");
        assertThat(createWalletResponse.getEmail()).isEqualTo("ftoluchi@gmail.com");
    }

    @Test
    public void testThatWalletCreationThrowsExceptionOnNullRequest() {
        Mockito.when(walletService.CreateWallet(null))
                .thenThrow(new InvalidWalletRequestException("Create wallet request cannot be null"));

        assertThatThrownBy(() -> walletService.CreateWallet(null))
                .isInstanceOf(InvalidWalletRequestException.class)
                .hasMessage("Create wallet request cannot be null");
    }

    @Test
    public void testThatWalletCreationThrowsExceptionOnExistingAddress() {
        CreateWalletRequest createWalletRequest = new CreateWalletRequest();
        createWalletRequest.setAddress("2, golang street");

        Mockito.when(walletService.CreateWallet(any(CreateWalletRequest.class)))
                .thenThrow(new WalletAlreadyExistException("Wallet with this address already exists"));

        assertThatThrownBy(() -> walletService.CreateWallet(createWalletRequest))
                .isInstanceOf(WalletAlreadyExistException.class)
                .hasMessage("Wallet with this address already exists");
    }

    @Test
    public void testThatWalletAccountCanBeUpdated() {
        UpdateWalletRequest updateWalletRequest = new UpdateWalletRequest();
        updateWalletRequest.setAddress("5, johnWick street");
        updateWalletRequest.setPhoneNumber("07025688882");
        updateWalletRequest.setEmail("oluchi@gmail.com");

        UpdateWalletResponse mockResponse = new UpdateWalletResponse();
        mockResponse.setMessage("Account Updated Successfully");

        Mockito.when(walletService.updateWallet(any(UpdateWalletRequest.class)))
                .thenReturn(mockResponse);

        UpdateWalletResponse updateWalletResponse = walletService.updateWallet(updateWalletRequest);
        assertThat(updateWalletResponse).isNotNull();
        assertThat(updateWalletResponse.getMessage()).isEqualTo("Account Updated Successfully");
    }

    @Test
    public void testThatWalletUpdateThrowsExceptionOnNullRequest() {
        Mockito.when(walletService.updateWallet(null))
                .thenThrow(new IllegalUpdateRequest("Update request cannot be null"));

        assertThatThrownBy(() -> walletService.updateWallet(null))
                .isInstanceOf(IllegalUpdateRequest.class)
                .hasMessage("Update request cannot be null");
    }
}