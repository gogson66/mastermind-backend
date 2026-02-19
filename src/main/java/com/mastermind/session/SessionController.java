package com.mastermind.session;

import com.mastermind.session.dto.SessionDtos;
import com.mastermind.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class SessionController {

    private final SessionService sessionService;

    // Logiraj novu sesiju
    @PostMapping("/api/sessions")
    public ResponseEntity<SessionDtos.SessionDto> logSession(
            @AuthenticationPrincipal User currentUser,
            @RequestBody SessionDtos.SessionRequest request) {
        return ResponseEntity.ok(sessionService.logSession(currentUser.getId(), request));
    }

    // Moje sesije
    @GetMapping("/api/sessions/me")
    public ResponseEntity<Page<SessionDtos.SessionDto>> getMySessions(
            @AuthenticationPrincipal User currentUser,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(sessionService.getUserSessions(currentUser.getId(), pageable));
    }

    // Tuđe sesije (javne)
    @GetMapping("/api/users/{userId}/sessions")
    public ResponseEntity<Page<SessionDtos.SessionDto>> getUserSessions(
            @PathVariable Long userId,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(sessionService.getUserSessions(userId, pageable));
    }

    // Javni feed
    @GetMapping("/api/feed")
    public ResponseEntity<Page<SessionDtos.SessionDto>> getFeed(
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(sessionService.getPublicFeed(pageable));
    }

    // Sesije za model
    @GetMapping("/api/models/{modelId}/sessions")
    public ResponseEntity<Page<SessionDtos.SessionDto>> getModelSessions(
            @PathVariable Long modelId,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(sessionService.getModelSessions(modelId, pageable));
    }

    // Update sesije
    @PatchMapping("/api/sessions/{sessionId}")
    public ResponseEntity<SessionDtos.SessionDto> updateSession(
            @PathVariable Long sessionId,
            @AuthenticationPrincipal User currentUser,
            @RequestBody SessionDtos.SessionRequest request) {
        return ResponseEntity.ok(sessionService.updateSession(sessionId, currentUser.getId(), request));
    }

    // Briši sesiju
    @DeleteMapping("/api/sessions/{sessionId}")
    public ResponseEntity<Void> deleteSession(
            @PathVariable Long sessionId,
            @AuthenticationPrincipal User currentUser) {
        sessionService.deleteSession(sessionId, currentUser.getId());
        return ResponseEntity.noContent().build();
    }
}
