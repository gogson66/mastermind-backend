package com.mastermind.session;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SessionRepository extends JpaRepository<Session, Long> {

    // Sve sesije od usera (paginated)
    Page<Session> findByUserIdOrderByLoggedAtDesc(Long userId, Pageable pageable);

    // Javne sesije za feed
    Page<Session> findByIsPublicTrueOrderByLoggedAtDesc(Pageable pageable);

    // Sesije za određenog modela
    Page<Session> findByModelIdAndIsPublicTrueOrderByLoggedAtDesc(Long modelId, Pageable pageable);

    // Broj sesija usera u godini
    @Query("""
        SELECT COUNT(s) FROM Session s
        WHERE s.user.id = :userId
        AND YEAR(s.loggedAt) = :year
    """)
    long countByUserIdAndYear(Long userId, int year);

    // Yearly wrapped - top modeli za usera
    @Query("""
        SELECT s.model, COUNT(s) as cnt FROM Session s
        WHERE s.user.id = :userId
        AND YEAR(s.loggedAt) = :year
        AND s.model IS NOT NULL
        GROUP BY s.model
        ORDER BY cnt DESC
        LIMIT 5
    """)
    List<Object[]> findTopModelsByUserAndYear(Long userId, int year);

    // Ukupan broj sesija po modelu (za model stats)
    @Query("""
        SELECT COUNT(s) FROM Session s
        WHERE s.model.id = :modelId
        AND s.isPublic = true
    """)
    long countPublicSessionsByModelId(Long modelId);

    // Sesije u određenom periodu
    List<Session> findByUserIdAndLoggedAtBetween(Long userId, LocalDateTime from, LocalDateTime to);

    // Prosjecna ocjena usera
    @Query("SELECT AVG(s.rating) FROM Session s WHERE s.user.id = :userId AND s.rating IS NOT NULL")
    Double findAverageRatingByUserId(Long userId);
}
