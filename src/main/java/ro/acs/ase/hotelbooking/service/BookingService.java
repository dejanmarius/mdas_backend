package ro.acs.ase.hotelbooking.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ro.acs.ase.hotelbooking.entity.Booking;
import ro.acs.ase.hotelbooking.entity.Client;
import ro.acs.ase.hotelbooking.entity.Employee;
import ro.acs.ase.hotelbooking.entity.Room;
import ro.acs.ase.hotelbooking.repository.BookingRepository;
import ro.acs.ase.hotelbooking.repository.ClientRepository;
import ro.acs.ase.hotelbooking.repository.EmployeeRepository;
import ro.acs.ase.hotelbooking.repository.RoomRepository;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final BookingRepository bookingRepository;
    private final ClientRepository clientRepository;
    private final RoomRepository roomRepository;
    private final EmployeeRepository employeeRepository;

    public Booking createBooking(Long clientId, Long roomId, Long employeeId, LocalDate start, LocalDate end) {
        if (start == null || end == null || !start.isBefore(end)) {
            throw new IllegalArgumentException("Invalid booking interval");
        }

        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new IllegalArgumentException("Client not found"));

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new IllegalArgumentException("Room not found"));

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found"));

        boolean roomAlreadyBooked = bookingRepository.existsByRoomAndDatesOverlap(
                room, start, end
        );

        if (roomAlreadyBooked) {
            throw new IllegalStateException("Room is already booked for this interval");
        }

        Booking booking = Booking.builder()
                .client(client)
                .room(room)
                .employee(employee)
                .startDate(start)
                .endDate(end)
                .build();

        return bookingRepository.save(booking);
    }

    public List<Booking> getBookingsForClient(Long clientId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new IllegalArgumentException("Client not found"));

        return bookingRepository.findByClient(client);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public void deleteBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found"));

        LocalDate today = LocalDate.now();
        LocalDate startDate = booking.getStartDate();

        long daysUntilStart = ChronoUnit.DAYS.between(today, startDate);

        if (daysUntilStart < 5) {
            throw new IllegalStateException(
                    "You can delete a booking only if 5 or more days remain until the start date."
            );
        }

        bookingRepository.delete(booking);
    }
}
