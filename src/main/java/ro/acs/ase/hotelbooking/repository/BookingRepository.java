package ro.acs.ase.hotelbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ro.acs.ase.hotelbooking.entity.Booking;
import ro.acs.ase.hotelbooking.entity.Client;
import ro.acs.ase.hotelbooking.entity.Room;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByClient(Client client);

    @Query("""
    select case when count(b) > 0 then true else false end
    from Booking b
    where b.room = :room
      and b.startDate < :end
      and b.endDate > :start
    """)
    boolean existsByRoomAndDatesOverlap(Room room,
                                        LocalDate start,
                                        LocalDate end);
}
