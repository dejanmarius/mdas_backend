package ro.acs.ase.hotelbooking.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ro.acs.ase.hotelbooking.entity.Room;
import ro.acs.ase.hotelbooking.entity.RoomType;
import ro.acs.ase.hotelbooking.repository.RoomRepository;
import ro.acs.ase.hotelbooking.repository.RoomTypeRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepository roomRepository;
    private final RoomTypeRepository roomTypeRepository;

    public List<Room> findAvailableRooms(LocalDate startDate, LocalDate endDate, BigDecimal maxPrice) {
        if (startDate == null || endDate == null || !startDate.isBefore(endDate)) {
            throw new IllegalArgumentException("Invalid interval");
        }
        return roomRepository.findAvailableRooms(startDate, endDate, maxPrice);
    }

    public Room createRoom(Integer roomNumber,
                           Integer floor,
                           Integer noPers,
                           BigDecimal price,
                           Long roomTypeId) {

        RoomType roomType = roomTypeRepository.findById(roomTypeId)
                .orElseThrow(() -> new IllegalArgumentException("Room type not found"));

        Room room = Room.builder()
                .roomNumber(roomNumber)  // 👈 NOU
                .floor(floor)
                .noPers(noPers)
                .price(price)
                .roomType(roomType)
                .build();

        return roomRepository.save(room);
    }
}
