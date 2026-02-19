package com.mastermind.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "models")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Model {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "onlyfans_username", unique = true)
    private String onlyfansUsername;

    @Column(name = "profile_image_url")
    private String profileImageUrl;

    private String description;

    @Column(name = "created_at")
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    // Koliko je puta ukupno logovano na ovaj model - computed via stats, ne u bazi
}
