package com.mastermind.user.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

public class UserDtos {

    @Data
    @Builder
    public static class UserProfileDto {
        private Long id;
        private String username;
        private String bio;
        private String avatarUrl;
        private boolean isPrivate;
        private LocalDateTime createdAt;
    }

    @Data
    public static class UpdateProfileRequest {
        private String bio;
        private String avatarUrl;
        private Boolean isPrivate;
    }
}
