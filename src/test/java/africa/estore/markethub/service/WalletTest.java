package africa.estore.markethub.service;

import africa.estore.markethub.walletService.data.repositories.WalletRepository;
import africa.estore.markethub.walletService.dtos.request.CreateWalletRequest;
import africa.estore.markethub.walletService.dtos.request.UpdateWalletRequest;
import africa.estore.markethub.walletService.dtos.response.CreateWalletResponse;
import africa.estore.markethub.walletService.dtos.response.UpdateWalletResponse;
import africa.estore.markethub.walletService.services.WalletService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.modelmapper.ModelMapper;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.ArgumentMatchers.any;


@SpringBootTest
public class WalletTest {

     @Mock
    private WalletRepository walletRepository;
    @Mock
    private final ModelMapper modelMapper;


    @BeforeEach
    public void setUp() {
        walletService = Mockito.mock(WalletService.class);
    }

    @Test
    public void testThatAccountCanBeCreated(){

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

//    @Test
//    public void testCanCreateAccountSuccesfully(){
//        String walletId  = "";
//        CreateWAlletResponse = walletService.createWAllet()
//    }
    @Test
    public void testThatWalletAccountCanBeUpdated(){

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
}