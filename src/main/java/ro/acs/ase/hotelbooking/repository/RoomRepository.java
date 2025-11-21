package ro.acs.ase.hotelbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ro.acs.ase.hotelbooking.entity.Room;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {
    @Query("""
        select r from Room r
        where (:maxPrice is null or r.price <= :maxPrice)
        and not exists (
            select b from Booking b
            where b.room = r
              and b.startDate < :endDate
              and b.endDate > :startDate
        )
        """)
    List<Room> findAvailableRooms(@Param("startDate") LocalDate startDate,
                                  @Param("endDate") LocalDate endDate,
                                  @Param("maxPrice") BigDecimal maxPrice);
}
