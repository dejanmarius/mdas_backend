package ro.acs.ase.hotelbooking.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateRoomRequest {

    @NotNull
    private Integer roomNumber;

    @NotNull
    private Integer floor;

    @NotNull
    @Min(1)
    private Integer noPers;

    @NotNull
    @Min(0)
    private BigDecimal price;

    @NotNull
    private Long roomTypeId;
}
