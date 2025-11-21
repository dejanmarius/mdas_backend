package ro.acs.ase.hotelbooking.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ro.acs.ase.hotelbooking.dto.request.CreateBookingRequest;
import ro.acs.ase.hotelbooking.dto.response.BookingResponse;
import ro.acs.ase.hotelbooking.entity.Booking;
import ro.acs.ase.hotelbooking.service.BookingService;

import java.time.temporal.ChronoUnit;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
@CrossOrigin
public class BookingController {
    private final BookingService bookingService;

    @GetMapping
    public ResponseEntity<List<BookingResponse>> getAllBookings() {
        List<Booking> bookings = bookingService.getAllBookings();

        List<BookingResponse> response = bookings.stream()
                .map(this::toResponse)
                .toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<BookingResponse>> getBookingsForClient(
            @PathVariable Long clientId) {

        List<Booking> bookings = bookingService.getBookingsForClient(clientId);

        List<BookingResponse> response = bookings.stream()
                .map(this::toResponse)
                .toList();

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<BookingResponse> createBooking(
            @Valid @RequestBody CreateBookingRequest request) {

        Booking booking = bookingService.createBooking(
                request.getClientId(),
                request.getRoomId(),
                request.getEmployeeId(),
                request.getStartDate(),
                request.getEndDate()
        );

        return ResponseEntity.ok(toResponse(booking));
    }

    private BookingResponse toResponse(Booking b) {
        long nights = ChronoUnit.DAYS.between(b.getStartDate(), b.getEndDate());
        if (nights < 0) nights = 0;

        return BookingResponse.builder()
                .id(b.getId())
                .clientId(b.getClient().getId())
                .clientName(b.getClient().getFirstName() + " " + b.getClient().getLastName())
                .roomId(b.getRoom().getId())
                .roomNumber(b.getRoom().getRoomNumber())             // 👈 NOU
                .roomTypeName(b.getRoom().getRoomType().getName())
                .startDate(b.getStartDate())
                .endDate(b.getEndDate())
                .totalPrice(
                        b.getRoom().getPrice().multiply(java.math.BigDecimal.valueOf(nights))
                )
                .employeeId(
                        b.getEmployee() != null ? b.getEmployee().getId() : null
                )
                .build();
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBooking(@PathVariable Long id) {
        bookingService.deleteBooking(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(IllegalStateException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST) // <-- Forcează răspunsul HTTP 400
    public Map<String, String> handleIllegalStateException(IllegalStateException ex) {
        // Returnăm mesajul ca un corp JSON, de exemplu:
        // {"message": "You can delete a booking only if 5 or more days remain until the start date."}
        return Collections.singletonMap("message", ex.getMessage());
    }

}
