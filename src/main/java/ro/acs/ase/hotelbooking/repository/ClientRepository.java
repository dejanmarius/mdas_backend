package ro.acs.ase.hotelbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.acs.ase.hotelbooking.entity.Client;

public interface ClientRepository  extends JpaRepository<Client, Long> {
}
