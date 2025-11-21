package ro.acs.ase.hotelbooking.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class RoomResponse {
    private Long id;
    private Integer roomNumber;
    private Integer floor;
    private Integer noPers;
    private BigDecimal price;
    private String roomTypeName;
}
