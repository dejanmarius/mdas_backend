package ro.acs.ase.hotelbooking.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ro.acs.ase.hotelbooking.dto.request.LoginRequest;
import ro.acs.ase.hotelbooking.dto.request.RegisterRequest;
import ro.acs.ase.hotelbooking.dto.response.ClientResponse;
import ro.acs.ase.hotelbooking.dto.response.EmployeeResponse;
import ro.acs.ase.hotelbooking.entity.Client;
import ro.acs.ase.hotelbooking.entity.Employee;
import ro.acs.ase.hotelbooking.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<EmployeeResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        Employee employee = authService.register(
                request.getUsername(),
                request.getPassword(),
                request.getFullName()
        );

        return ResponseEntity.ok(EmployeeResponse.builder()
                .id(employee.getId())
                .username(employee.getUsername())
                .fullName(employee.getFullName())
                .build());
    }

    @PostMapping("/login")
    public ResponseEntity<EmployeeResponse> login(
            @Valid @RequestBody LoginRequest request) {

        Employee employee = authService.login(
                request.getUsername(),
                request.getPassword()
        );

        return ResponseEntity.ok(EmployeeResponse.builder()
                .id(employee.getId())
                .username(employee.getUsername())
                .fullName(employee.getFullName())
                .build());
    }
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleIllegalArgumentException(IllegalArgumentException ex) {
        return ex.getMessage();
    }
}
