package ro.acs.ase.hotelbooking.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ro.acs.ase.hotelbooking.dto.request.CreateRoomRequest;
import ro.acs.ase.hotelbooking.dto.response.RoomResponse;
import ro.acs.ase.hotelbooking.entity.Room;
import ro.acs.ase.hotelbooking.service.RoomService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
public class RoomController {
    private final RoomService roomService;

    @GetMapping("/available")
    public ResponseEntity<List<RoomResponse>> getAvailableRooms(
            @RequestParam("from")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            @NotNull LocalDate from,

            @RequestParam("to")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            @NotNull LocalDate to,

            @RequestParam(value = "maxPrice", required = false)
            BigDecimal maxPrice
    ) {
        List<Room> rooms = roomService.findAvailableRooms(from, to, maxPrice);

        List<RoomResponse> response = rooms.stream()
                .map(r -> RoomResponse.builder()
                        .id(r.getId())
                        .roomNumber(r.getRoomNumber())
                        .floor(r.getFloor())
                        .noPers(r.getNoPers())
                        .price(r.getPrice())
                        .roomTypeName(r.getRoomType().getName())
                        .build())
                .toList();

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<RoomResponse> createRoom(
            @Valid @RequestBody CreateRoomRequest request) {

        Room room = roomService.createRoom(
                request.getRoomNumber(),
                request.getFloor(),
                request.getNoPers(),
                request.getPrice(),
                request.getRoomTypeId()
        );

        RoomResponse response = RoomResponse.builder()
                .id(room.getId())
                .roomNumber(room.getRoomNumber())
                .floor(room.getFloor())
                .noPers(room.getNoPers())
                .price(room.getPrice())
                .roomTypeName(room.getRoomType().getName())
                .build();

        return ResponseEntity.ok(response);
    }

    @ExceptionHandler(IllegalStateException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleIllegalStateException(IllegalStateException ex) {

        return Collections.singletonMap("message", ex.getMessage());
    }
}
