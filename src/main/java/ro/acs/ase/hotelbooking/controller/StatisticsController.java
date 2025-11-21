package ro.acs.ase.hotelbooking.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ro.acs.ase.hotelbooking.dto.response.SeasonStatisticsResponse;
import ro.acs.ase.hotelbooking.entity.SeasonStatistics;
import ro.acs.ase.hotelbooking.service.StatisticsService;

import java.util.List;

@RestController
@RequestMapping("/api/statistics")
@RequiredArgsConstructor
@CrossOrigin
public class StatisticsController {
    private final StatisticsService statisticsService;

    @GetMapping("/seasons")
    public ResponseEntity<List<SeasonStatisticsResponse>> getStatisticsBySeason() {
        List<SeasonStatistics> stats = statisticsService.getBookingsStatisticsBySeason();

        List<SeasonStatisticsResponse> response = stats.stream()
                .map(s -> SeasonStatisticsResponse.builder()
                        .season(s.getSeason())
                        .totalBookings(s.getTotalBookings())
                        .totalValue(s.getTotalValue())
                        .build())
                .toList();

        return ResponseEntity.ok(response);
    }
}
