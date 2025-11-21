package ro.acs.ase.hotelbooking.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ro.acs.ase.hotelbooking.entity.Room;
import ro.acs.ase.hotelbooking.repository.RoomRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RoomServiceTest {

    @Mock
    private RoomRepository roomRepository;

    @InjectMocks
    private RoomService roomService;

    @Test
    void findAvailableRooms_returnsRoomsFromRepository() {

        LocalDate from = LocalDate.of(2025, 11, 20);
        LocalDate to = LocalDate.of(2025, 11, 25);
        BigDecimal maxPrice = BigDecimal.valueOf(300);

        Room room1 = new Room();
        room1.setId(1L);
        Room room2 = new Room();
        room2.setId(2L);

        when(roomRepository.findAvailableRooms(from, to, maxPrice))
                .thenReturn(List.of(room1, room2));
        List<Room> result = roomService.findAvailableRooms(from, to, maxPrice);


        assertThat(result).hasSize(2);
        assertThat(result).extracting(Room::getId)
                .containsExactly(1L, 2L);
    }

    @Test
    void findAvailableRooms_throwsOnInvalidInterval() {
        LocalDate from = LocalDate.of(2025, 11, 25);
        LocalDate to = LocalDate.of(2025, 11, 20);

        assertThatThrownBy(() ->
                roomService.findAvailableRooms(from, to, BigDecimal.valueOf(300)))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
