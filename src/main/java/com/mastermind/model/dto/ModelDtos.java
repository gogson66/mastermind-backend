package com.mastermind.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

public class ModelDtos {

    @Data
    public static class CreateModelRequest {
        @NotBlank
        private String name;
        private String onlyfansUsername;
        private String profileImageUrl;
        private String description;
    }

    @Data
    @Builder
    public static class ModelDto {
        private Long id;
        private String name;
        private String onlyfansUsername;
        private String profileImageUrl;
        private String description;
    }
}
