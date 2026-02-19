package com.mastermind.session;

import com.mastermind.exception.ResourceNotFoundException;
import com.mastermind.exception.UnauthorizedException;
import com.mastermind.model.Model;
import com.mastermind.model.ModelRepository;
import com.mastermind.session.dto.SessionDtos;
import com.mastermind.user.User;
import com.mastermind.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SessionService {

    private final SessionRepository sessionRepository;
    private final UserRepository userRepository;
    private final ModelRepository modelRepository;

    public SessionDtos.SessionDto logSession(Long userId, SessionDtos.SessionRequest request) {
        var user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Korisnik nije pronađen"));

        Model model = null;
        if (request.getModelId() != null) {
            model = modelRepository.findById(request.getModelId())
                    .orElseThrow(() -> new ResourceNotFoundException("Model nije pronađen"));
        }

        var session = Session.builder()
                .user(user)
                .model(model)
                .loggedAt(request.getLoggedAt() != null ? request.getLoggedAt() : LocalDateTime.now())
                .durationMinutes(request.getDurationMinutes())
                .rating(request.getRating())
                .review(request.getReview())
                .isPublic(request.isPublic())
                .build();

        sessionRepository.save(session);
        return mapToDto(session);
    }

    public Page<SessionDtos.SessionDto> getUserSessions(Long userId, Pageable pageable) {
        return sessionRepository.findByUserIdOrderByLoggedAtDesc(userId, pageable)
                .map(this::mapToDto);
    }

    public Page<SessionDtos.SessionDto> getPublicFeed(Pageable pageable) {
        return sessionRepository.findByIsPublicTrueOrderByLoggedAtDesc(pageable)
                .map(this::mapToDto);
    }

    public Page<SessionDtos.SessionDto> getModelSessions(Long modelId, Pageable pageable) {
        return sessionRepository.findByModelIdAndIsPublicTrueOrderByLoggedAtDesc(modelId, pageable)
                .map(this::mapToDto);
    }

    public void deleteSession(Long sessionId, Long userId) {
        var session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new ResourceNotFoundException("Sesija nije pronađena"));

        if (!session.getUser().getId().equals(userId)) {
            throw new UnauthorizedException("Nije tvoja sesija");
        }

        sessionRepository.delete(session);
    }

    public SessionDtos.SessionDto updateSession(Long sessionId, Long userId, SessionDtos.SessionRequest request) {
        var session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new ResourceNotFoundException("Sesija nije pronađena"));

        if (!session.getUser().getId().equals(userId)) {
            throw new UnauthorizedException("Nije tvoja sesija");
        }

        if (request.getRating() != null) session.setRating(request.getRating());
        if (request.getReview() != null) session.setReview(request.getReview());
        session.setPublic(request.isPublic());

        sessionRepository.save(session);
        return mapToDto(session);
    }

    private SessionDtos.SessionDto mapToDto(Session session) {
        SessionDtos.SessionDto.ModelInfo modelInfo = null;
        if (session.getModel() != null) {
            modelInfo = SessionDtos.SessionDto.ModelInfo.builder()
                    .id(session.getModel().getId())
                    .name(session.getModel().getName())
                    .onlyfansUsername(session.getModel().getOnlyfansUsername())
                    .profileImageUrl(session.getModel().getProfileImageUrl())
                    .build();
        }

        return SessionDtos.SessionDto.builder()
                .id(session.getId())
                .userId(session.getUser().getId())
                .username(session.getUser().getUsername())
                .model(modelInfo)
                .loggedAt(session.getLoggedAt())
                .durationMinutes(session.getDurationMinutes())
                .rating(session.getRating())
                .review(session.getReview())
                .isPublic(session.isPublic())
                .build();
    }
}
