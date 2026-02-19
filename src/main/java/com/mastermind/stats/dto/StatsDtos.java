package com.mastermind.stats.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

public class StatsDtos {

    @Data
    @Builder
    public static class YearlyWrappedDto {
        private int year;
        private long totalSessions;
        private Double averageRating;
        private Integer totalMinutes;
        private List<TopModelEntry> topModels;
        private String mostActiveMonth;
        private long longestStreak; // uzastopni dani
    }

    @Data
    @Builder
    public static class TopModelEntry {
        private Long modelId;
        private String modelName;
        private String onlyfansUsername;
        private String profileImageUrl;
        private long sessionCount;
        private int rank;
    }

    @Data
    @Builder
    public static class ModelStatsDto {
        private Long modelId;
        private String modelName;
        private String onlyfansUsername;
        private long totalSessions; // ukupno svih korisnika
        private int globalRank;     // pozicija na globalnom leaderboardu
        private boolean isTopTen;
    }

    @Data
    @Builder
    public static class LeaderboardEntry {
        private int rank;
        private Long modelId;
        private String modelName;
        private String onlyfansUsername;
        private String profileImageUrl;
        private long sessionCount;
    }
}
