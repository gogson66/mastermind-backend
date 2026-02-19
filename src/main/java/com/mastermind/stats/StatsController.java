package com.mastermind.stats;

import com.mastermind.stats.dto.StatsDtos;
import com.mastermind.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/stats")
@RequiredArgsConstructor
public class StatsController {

    private final StatsService statsService;

    // Moj yearly wrapped
    @GetMapping("/wrapped/{year}")
    public ResponseEntity<StatsDtos.YearlyWrappedDto> getMyWrapped(
            @AuthenticationPrincipal User currentUser,
            @PathVariable int year) {
        return ResponseEntity.ok(statsService.getYearlyWrapped(currentUser.getId(), year));
    }

    // Shortcut za trenutnu godinu
    @GetMapping("/wrapped")
    public ResponseEntity<StatsDtos.YearlyWrappedDto> getMyWrappedCurrentYear(
            @AuthenticationPrincipal User currentUser) {
        int currentYear = LocalDate.now().getYear();
        return ResponseEntity.ok(statsService.getYearlyWrapped(currentUser.getId(), currentYear));
    }

    // Globalni leaderboard za modele (javno)
    @GetMapping("/leaderboard")
    public ResponseEntity<List<StatsDtos.LeaderboardEntry>> getLeaderboard(
            @RequestParam(defaultValue = "10") int limit) {
        return ResponseEntity.ok(statsService.getGlobalLeaderboard(Math.min(limit, 50)));
    }

    // Stats za konkretan model
    @GetMapping("/models/{modelId}")
    public ResponseEntity<StatsDtos.ModelStatsDto> getModelStats(@PathVariable Long modelId) {
        return ResponseEntity.ok(statsService.getModelStats(modelId));
    }
}
