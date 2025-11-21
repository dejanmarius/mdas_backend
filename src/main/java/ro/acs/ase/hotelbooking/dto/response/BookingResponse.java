package ro.acs.ase.hotelbooking.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class BookingResponse {
    private Long id;
    private Long clientId;
    private String clientName;
    private Long roomId;
    private Integer roomNumber;
    private Long employeeId;
    private String roomTypeName;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal totalPrice;
}
