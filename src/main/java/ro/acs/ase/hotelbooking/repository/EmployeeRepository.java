package ro.acs.ase.hotelbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.acs.ase.hotelbooking.entity.Employee;

import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Optional<Employee> findByUsername(String username);
}
