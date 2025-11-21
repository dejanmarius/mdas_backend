package ro.acs.ase.hotelbooking.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ro.acs.ase.hotelbooking.entity.Booking;
import ro.acs.ase.hotelbooking.entity.Season;
import ro.acs.ase.hotelbooking.entity.SeasonStatistics;
import ro.acs.ase.hotelbooking.repository.BookingRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StatisticsService {
    private final BookingRepository bookingRepository;

    public List<SeasonStatistics> getBookingsStatisticsBySeason() {
        List<Booking> allBookings = bookingRepository.findAll();


        Map<Season, SeasonStatistics> statsMap = new EnumMap<>(Season.class);


        for (Season season : Season.values()) {
            statsMap.put(season, SeasonStatistics.builder()
                    .season(season)
                    .totalBookings(0)
                    .totalValue(BigDecimal.ZERO)
                    .build());
        }

        for (Booking booking : allBookings) {
            Season season = getSeasonForDate(booking.getStartDate());

            long nights = ChronoUnit.DAYS.between(
                    booking.getStartDate(),
                    booking.getEndDate()
            );

            if (nights <= 0) {
                continue;
            }

            BigDecimal bookingValue = booking.getRoom().getPrice()
                    .multiply(BigDecimal.valueOf(nights));

            statsMap.computeIfPresent(season, (k, current) -> SeasonStatistics.builder()
                    .season(season)
                    .totalBookings(current.getTotalBookings() + 1)
                    .totalValue(current.getTotalValue().add(bookingValue))
                    .build());
        }


        return List.of(
                statsMap.get(Season.SPRING),
                statsMap.get(Season.SUMMER),
                statsMap.get(Season.AUTUMN),
                statsMap.get(Season.WINTER)
        );
    }

    private Season getSeasonForDate(LocalDate date) {
        int month = date.getMonthValue();

        return switch (month) {
            case 3, 4, 5 -> Season.SPRING;
            case 6, 7, 8 -> Season.SUMMER;
            case 9, 10, 11 -> Season.AUTUMN;
            case 12, 1, 2 -> Season.WINTER;
            default -> throw new IllegalArgumentException("Invalid month: " + month);
        };
    }
}
