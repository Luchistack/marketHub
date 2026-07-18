package africa.estore.markethub.walletService.dtos.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateWalletRequest {
    private String firstName;
    private String lastname;
    private int age;
    private String email;
    private String phoneNumber;
    private String address;
    private int bvn;
    private int nin;
    private String password;

}
