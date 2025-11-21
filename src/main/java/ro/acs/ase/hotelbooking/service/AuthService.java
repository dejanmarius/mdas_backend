package ro.acs.ase.hotelbooking.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import ro.acs.ase.hotelbooking.entity.Employee;
import ro.acs.ase.hotelbooking.repository.EmployeeRepository;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final EmployeeRepository employeeRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public Employee register(String username,
                             String rawPassword,
                             String fullName) {

        if (employeeRepository.findByUsername(username).isPresent()) {
            throw new IllegalStateException("Username already exists");
        }

        String encoded = passwordEncoder.encode(rawPassword);

        Employee employee = Employee.builder()
                .username(username)
                .password(encoded)
                .fullName(fullName)
                .build();

        return employeeRepository.save(employee);
    }

    public Employee login(String username, String rawPassword) {
        Employee employee = employeeRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        if (!passwordEncoder.matches(rawPassword, employee.getPassword())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        return employee;
    }
}
