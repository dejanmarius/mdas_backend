package ro.acs.ase.hotelbooking.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ro.acs.ase.hotelbooking.entity.Booking;
import ro.acs.ase.hotelbooking.entity.Client;
import ro.acs.ase.hotelbooking.entity.Employee;
import ro.acs.ase.hotelbooking.entity.Room;
import ro.acs.ase.hotelbooking.repository.BookingRepository;
import ro.acs.ase.hotelbooking.repository.ClientRepository;
import ro.acs.ase.hotelbooking.repository.EmployeeRepository;
import ro.acs.ase.hotelbooking.repository.RoomRepository;

import java.time.LocalDate;
import java.util.Optional;
import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BookingServiceTest {
    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private ClientRepository clientRepository;

    @Mock
    private RoomRepository roomRepository;

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private BookingService bookingService;

    @Test
    void createBooking_createsAndReturnsBooking() {
        Long clientId = 1L;
        Long employeeId = 2L;
        Long roomId = 5L;
        LocalDate start = LocalDate.of(2025, 11, 20);
        LocalDate end = LocalDate.of(2025, 11, 23);

        Client client = new Client();
        client.setId(clientId);

        Room room = new Room();
        room.setId(roomId);

        Employee employee = new Employee();
        employee.setId(employeeId);

        Booking savedBooking = new Booking();
        savedBooking.setId(10L);
        savedBooking.setClient(client);
        savedBooking.setEmployee(employee);
        savedBooking.setRoom(room);

        when(clientRepository.findById(clientId)).thenReturn(Optional.of(client));
        when(roomRepository.findById(roomId)).thenReturn(Optional.of(room));
        when(employeeRepository.findById(employeeId)).thenReturn(Optional.of(employee));
        when(bookingRepository.save(any(Booking.class))).thenReturn(savedBooking);

        Booking result = bookingService.createBooking(clientId, roomId, employeeId, start, end);

        assertThat(result.getId()).isEqualTo(10L);
        assertThat(result.getClient().getId()).isEqualTo(clientId);
        assertThat(result.getRoom().getId()).isEqualTo(roomId);
        assertThat(result.getEmployee().getId()).isEqualTo(employeeId);
    }

    @Test
    void getBookingsForClient_returnsBookings() {
        Long clientId = 2L;
        Client c = new Client();
        c.setId(clientId);

        Booking b1 = new Booking();
        b1.setId(1L);
        Booking b2 = new Booking();
        b2.setId(2L);

        when(clientRepository.findById(clientId)).thenReturn(Optional.of(c));
        when(bookingRepository.findByClient(c)).thenReturn(List.of(b1, b2));

        List<Booking> result = bookingService.getBookingsForClient(clientId);

        assertThat(result).hasSize(2);
        assertThat(result).extracting(Booking::getId)
                .containsExactly(1L, 2L);
    }

    void getAllBookings_returnsAllBookings() {
        Booking b1 = new Booking();
        b1.setId(1L);
        Booking b2 = new Booking();
        b2.setId(2L);
        Booking b3 = new Booking();
        b3.setId(3L);

        when(bookingRepository.findAll()).thenReturn(List.of(b1, b2, b3));

        List<Booking> result = bookingService.getAllBookings();

        assertThat(result).hasSize(3);
        assertThat(result)
                .extracting(Booking::getId)
                .containsExactly(1L, 2L, 3L);
    }
}
