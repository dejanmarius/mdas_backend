package ro.acs.ase.hotelbooking.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ro.acs.ase.hotelbooking.entity.Booking;
import ro.acs.ase.hotelbooking.entity.Room;
import ro.acs.ase.hotelbooking.entity.Season;
import ro.acs.ase.hotelbooking.entity.SeasonStatistics;
import ro.acs.ase.hotelbooking.repository.BookingRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;
@ExtendWith(MockitoExtension.class)
public class StatisticsServiceTest {
    @Mock
    private BookingRepository bookingRepository;

    @InjectMocks
    private StatisticsService statisticsService;
    @Test
    void getBookingsStatisticsBySeason_computesTotalsPerSeason() {

        Room springRoom = new Room();
        springRoom.setPrice(BigDecimal.valueOf(100));

        Room summerRoom = new Room();
        summerRoom.setPrice(BigDecimal.valueOf(50));

        Room autumnRoom = new Room();
        autumnRoom.setPrice(BigDecimal.valueOf(200));

        Room winterRoom = new Room();
        winterRoom.setPrice(BigDecimal.valueOf(80));

        Booking springBooking = new Booking();
        springBooking.setRoom(springRoom);
        springBooking.setStartDate(LocalDate.of(2025, 3, 10));
        springBooking.setEndDate(LocalDate.of(2025, 3, 12));

        Booking summerBooking = new Booking();
        summerBooking.setRoom(summerRoom);
        summerBooking.setStartDate(LocalDate.of(2025, 7, 1));
        summerBooking.setEndDate(LocalDate.of(2025, 7, 4));

        Booking autumnBooking = new Booking();
        autumnBooking.setRoom(autumnRoom);
        autumnBooking.setStartDate(LocalDate.of(2025, 10, 5));
        autumnBooking.setEndDate(LocalDate.of(2025, 10, 6));

        Booking winterBooking = new Booking();
        winterBooking.setRoom(winterRoom);
        winterBooking.setStartDate(LocalDate.of(2025, 12, 20));
        winterBooking.setEndDate(LocalDate.of(2025, 12, 22));

        when(bookingRepository.findAll())
                .thenReturn(List.of(springBooking, summerBooking, autumnBooking, winterBooking));

        List<SeasonStatistics> stats = statisticsService.getBookingsStatisticsBySeason();

        assertThat(stats).hasSize(4);

        SeasonStatistics springStats = stats.stream()
                .filter(s -> s.getSeason() == Season.SPRING)
                .findFirst()
                .orElseThrow();

        SeasonStatistics summerStats = stats.stream()
                .filter(s -> s.getSeason() == Season.SUMMER)
                .findFirst()
                .orElseThrow();

        SeasonStatistics autumnStats = stats.stream()
                .filter(s -> s.getSeason() == Season.AUTUMN)
                .findFirst()
                .orElseThrow();

        SeasonStatistics winterStats = stats.stream()
                .filter(s -> s.getSeason() == Season.WINTER)
                .findFirst()
                .orElseThrow();

        assertThat(springStats.getTotalBookings()).isEqualTo(1);
        assertThat(springStats.getTotalValue()).isEqualByComparingTo("200");
        assertThat(summerStats.getTotalBookings()).isEqualTo(1);
        assertThat(summerStats.getTotalValue()).isEqualByComparingTo("150");
        assertThat(autumnStats.getTotalBookings()).isEqualTo(1);
        assertThat(autumnStats.getTotalValue()).isEqualByComparingTo("200");
        assertThat(winterStats.getTotalBookings()).isEqualTo(1);
        assertThat(winterStats.getTotalValue()).isEqualByComparingTo("160");
    }
}
