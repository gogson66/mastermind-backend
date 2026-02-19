package com.mastermind.session.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

public class SessionDtos {

    @Data
    public static class SessionRequest {
        private Long modelId; // nullable

        @Min(1) @Max(1440)
        private Integer durationMinutes; // nullable

        @Min(1) @Max(5)
        private Integer rating; // nullable

        private String review; // nullable

        private boolean isPublic = true;

        private LocalDateTime loggedAt; // ako nije sada
    }

    @Data
    @Builder
    public static class SessionDto {
        private Long id;
        private Long userId;
        private String username;
        private ModelInfo model; // nullable
        private LocalDateTime loggedAt;
        private Integer durationMinutes;
        private Integer rating;
        private String review;
        private boolean isPublic;

        @Data
        @Builder
        public static class ModelInfo {
            private Long id;
            private String name;
            private String onlyfansUsername;
            private String profileImageUrl;
        }
    }
}
