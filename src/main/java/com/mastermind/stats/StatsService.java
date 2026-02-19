package com.mastermind.stats;

import com.mastermind.model.Model;
import com.mastermind.model.ModelRepository;
import com.mastermind.session.SessionRepository;
import com.mastermind.stats.dto.StatsDtos;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StatsService {

    private final SessionRepository sessionRepository;
    private final ModelRepository modelRepository;

    public StatsDtos.YearlyWrappedDto getYearlyWrapped(Long userId, int year) {
        long totalSessions = sessionRepository.countByUserIdAndYear(userId, year);
        Double averageRating = sessionRepository.findAverageRatingByUserId(userId);

        List<Object[]> topModelsRaw = sessionRepository.findTopModelsByUserAndYear(userId, year);
        List<StatsDtos.TopModelEntry> topModels = new ArrayList<>();

        for (int i = 0; i < topModelsRaw.size(); i++) {
            Object[] row = topModelsRaw.get(i);
            Model model = (Model) row[0];
            long count = (long) row[1];

            topModels.add(StatsDtos.TopModelEntry.builder()
                    .modelId(model.getId())
                    .modelName(model.getName())
                    .onlyfansUsername(model.getOnlyfansUsername())
                    .profileImageUrl(model.getProfileImageUrl())
                    .sessionCount(count)
                    .rank(i + 1)
                    .build());
        }

        return StatsDtos.YearlyWrappedDto.builder()
                .year(year)
                .totalSessions(totalSessions)
                .averageRating(averageRating)
                .topModels(topModels)
                .build();
    }

    public List<StatsDtos.LeaderboardEntry> getGlobalLeaderboard(int limit) {
        List<Model> topModels = modelRepository.findTopModelsBySessionCount(limit);
        List<StatsDtos.LeaderboardEntry> leaderboard = new ArrayList<>();

        for (int i = 0; i < topModels.size(); i++) {
            Model model = topModels.get(i);
            long count = sessionRepository.countPublicSessionsByModelId(model.getId());

            leaderboard.add(StatsDtos.LeaderboardEntry.builder()
                    .rank(i + 1)
                    .modelId(model.getId())
                    .modelName(model.getName())
                    .onlyfansUsername(model.getOnlyfansUsername())
                    .profileImageUrl(model.getProfileImageUrl())
                    .sessionCount(count)
                    .build());
        }

        return leaderboard;
    }

    public StatsDtos.ModelStatsDto getModelStats(Long modelId) {
        var model = modelRepository.findById(modelId)
                .orElseThrow(() -> new RuntimeException("Model nije pronađen"));

        long totalSessions = sessionRepository.countPublicSessionsByModelId(modelId);
        List<StatsDtos.LeaderboardEntry> leaderboard = getGlobalLeaderboard(10);
        int rank = leaderboard.stream()
                .filter(e -> e.getModelId().equals(modelId))
                .findFirst()
                .map(StatsDtos.LeaderboardEntry::getRank)
                .orElse(-1);

        return StatsDtos.ModelStatsDto.builder()
                .modelId(model.getId())
                .modelName(model.getName())
                .onlyfansUsername(model.getOnlyfansUsername())
                .totalSessions(totalSessions)
                .globalRank(rank)
                .isTopTen(rank > 0 && rank <= 10)
                .build();
    }
}
