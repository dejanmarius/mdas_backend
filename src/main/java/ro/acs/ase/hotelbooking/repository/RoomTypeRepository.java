package ro.acs.ase.hotelbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.acs.ase.hotelbooking.entity.RoomType;

public interface RoomTypeRepository extends JpaRepository<RoomType, Long> {
}
