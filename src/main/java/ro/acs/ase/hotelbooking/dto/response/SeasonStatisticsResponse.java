package ro.acs.ase.hotelbooking.dto.response;

import lombok.Builder;
import lombok.Data;
import ro.acs.ase.hotelbooking.entity.Season;

import java.math.BigDecimal;

@Data
@Builder
public class SeasonStatisticsResponse {
    private Season season;
    private long totalBookings;
    private BigDecimal totalValue;
}
