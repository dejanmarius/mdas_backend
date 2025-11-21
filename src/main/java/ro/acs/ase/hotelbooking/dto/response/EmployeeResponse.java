package ro.acs.ase.hotelbooking.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EmployeeResponse {

    private Long id;
    private String username;
    private String fullName;
    private String role;
}
