package com.mastermind.model;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ModelRepository extends JpaRepository<Model, Long> {
    Optional<Model> findByOnlyfansUsername(String onlyfansUsername);
    List<Model> findByNameContainingIgnoreCase(String name);

    // Top modeli po broju sesija
    @Query("""
        SELECT m FROM Model m
        JOIN Session s ON s.model = m
        WHERE s.isPublic = true
        GROUP BY m
        ORDER BY COUNT(s) DESC
        LIMIT :limit
    """)
    List<Model> findTopModelsBySessionCount(int limit);
}
