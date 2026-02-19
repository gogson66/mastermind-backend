package com.mastermind.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

public class AuthDtos {

    @Data
    public static class RegisterRequest {
        @NotBlank(message = "Username je obavezan")
        @Size(min = 3, max = 30, message = "Username mora biti između 3 i 30 karaktera")
        private String username;

        @NotBlank(message = "Email je obavezan")
        @Email(message = "Email nije validan")
        private String email;

        @NotBlank(message = "Password je obavezan")
        @Size(min = 6, message = "Password mora imati najmanje 6 karaktera")
        private String password;
    }

    @Data
    public static class LoginRequest {
        @NotBlank
        private String username; // može biti username ili email
        @NotBlank
        private String password;
    }

    @Data
    @lombok.Builder
    public static class AuthResponse {
        private String token;
        private String username;
        private Long userId;
    }
}
