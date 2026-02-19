package com.mastermind.user;

import com.mastermind.exception.ResourceNotFoundException;
import com.mastermind.user.dto.UserDtos;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Korisnik nije pronađen: " + username));
    }

    public UserDtos.UserProfileDto getProfile(String username) {
        var user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Korisnik nije pronađen"));
        return mapToDto(user);
    }

    public UserDtos.UserProfileDto updateProfile(String username, UserDtos.UpdateProfileRequest request) {
        var user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Korisnik nije pronađen"));

        if (request.getBio() != null) user.setBio(request.getBio());
        if (request.getAvatarUrl() != null) user.setAvatarUrl(request.getAvatarUrl());
        if (request.getIsPrivate() != null) user.setPrivate(request.getIsPrivate());

        userRepository.save(user);
        return mapToDto(user);
    }

    private UserDtos.UserProfileDto mapToDto(User user) {
        return UserDtos.UserProfileDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .bio(user.getBio())
                .avatarUrl(user.getAvatarUrl())
                .isPrivate(user.isPrivate())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
