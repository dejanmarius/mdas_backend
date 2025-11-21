package ro.acs.ase.hotelbooking.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@Builder
public class SeasonStatistics {
    private Season season;
    private long totalBookings;
    private BigDecimal totalValue;
}
