package ro.acs.ase.hotelbooking.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import ro.acs.ase.hotelbooking.entity.Employee;
import ro.acs.ase.hotelbooking.repository.EmployeeRepository;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
public class AuthServiceRegisterTest {

    @Mock
    private EmployeeRepository employeeRepository;


    @InjectMocks
    private AuthService authService;

    @Test
    void register_createsNewEmployeeWithEncodedPassword() {
        String username = "username";
        String password = "password";
        String fullName = "fullname";

        when(employeeRepository.findByUsername(username)).thenReturn(Optional.empty());
        when(employeeRepository.save(any(Employee.class))).thenAnswer(invocation -> invocation.getArguments()[0]);

        Employee result = authService.register(username, password, fullName);

        assertThat(result.getUsername()).isEqualTo(username);
        assertThat(result.getFullName()).isEqualTo(fullName);
        assertThat(result.getPassword()).isNotEqualTo(password);
        assertThat(new BCryptPasswordEncoder().matches(password, result.getPassword()))
                .isTrue();

        verify(employeeRepository, times(1)).save(any(Employee.class));
    }

    @Test
    void register_throwsExceptionIfUsernameExists() {
        String existingUsername = "existingUser";

        when(employeeRepository.findByUsername(existingUsername))
                .thenReturn(Optional.of(new Employee()));

        assertThatThrownBy(() ->
                authService.register(existingUsername, "password", "fullname")
        ).isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("Username already exists");


        verify(employeeRepository, never()).save(any(Employee.class));
    }


    @Test
    void login_returnsEmployeeIfCredentialsAreValid() {
        String username = "validUser";
        String rawPassword = "corectPass";

        String hashedPassword = new BCryptPasswordEncoder().encode(rawPassword);
        Employee employee = Employee.builder()
                .username(username)
                .password(hashedPassword)
                .build();

        when(employeeRepository.findByUsername(username)).thenReturn(Optional.of(employee));

        Employee result = authService.login(username, rawPassword);

        assertThat(result).isNotNull();
        assertThat(result.getUsername()).isEqualTo(username);
    }

    @Test
    void login_throwsIfPasswordInvalid() {
        String username = "validUser";
        String correctHashedPassword = new BCryptPasswordEncoder().encode("correctPassword");

        Employee employee = Employee.builder()
                .username(username)
                .password(correctHashedPassword)
                .build();

        when(employeeRepository.findByUsername(username)).thenReturn(Optional.of(employee));

        assertThatThrownBy(() ->
                authService.login(username, "wrongPassword")
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Invalid credentials");
    }

    @Test
    void login_throwsIfUsernameNotFound() {
        String unknownUsername = "unknownUser";

        when(employeeRepository.findByUsername(unknownUsername))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() ->
                authService.login(unknownUsername, "anyPass")
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Invalid credentials");
    }
}