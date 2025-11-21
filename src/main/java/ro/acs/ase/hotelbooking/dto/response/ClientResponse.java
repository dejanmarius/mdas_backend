package ro.acs.ase.hotelbooking.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ClientResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
}
