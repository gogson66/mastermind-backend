package com.mastermind.user;

import com.mastermind.user.dto.UserDtos;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/{username}")
    public ResponseEntity<UserDtos.UserProfileDto> getProfile(@PathVariable String username) {
        return ResponseEntity.ok(userService.getProfile(username));
    }

    @PatchMapping("/me")
    public ResponseEntity<UserDtos.UserProfileDto> updateProfile(
            @AuthenticationPrincipal User currentUser,
            @RequestBody UserDtos.UpdateProfileRequest request) {
        return ResponseEntity.ok(userService.updateProfile(currentUser.getUsername(), request));
    }

    @GetMapping("/me")
    public ResponseEntity<UserDtos.UserProfileDto> getMe(@AuthenticationPrincipal User currentUser) {
        return ResponseEntity.ok(userService.getProfile(currentUser.getUsername()));
    }
}
