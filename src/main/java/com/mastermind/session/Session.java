package com.mastermind.session;

import com.mastermind.model.Model;
import com.mastermind.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "sessions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Session {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Nullable - ne mora biti niko
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "model_id")
    private Model model;

    @Column(name = "logged_at", nullable = false)
    @Builder.Default
    private LocalDateTime loggedAt = LocalDateTime.now();

    // Trajanje u minutama, opcionalno
    @Column(name = "duration_minutes")
    private Integer durationMinutes;

    // Ocjena 1-5
    @Column
    private Integer rating;

    // Recenzija, opcionalno
    @Column(columnDefinition = "TEXT")
    private String review;

    // Da li je ovaj log javno vidljiv
    @Column(name = "is_public")
    @Builder.Default
    private boolean isPublic = true;
}
