package ro.acs.ase.hotelbooking.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class CreateClientRequest {

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @Email
    @NotBlank
    private String email;
    @Pattern(regexp = "^[0-9\\s\\-\\+()]*$", message = "Numărul de telefon conține caractere invalide.")
    private String phone;
}
