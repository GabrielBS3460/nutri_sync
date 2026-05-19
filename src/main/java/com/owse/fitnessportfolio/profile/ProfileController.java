package com.owse.fitnessportfolio.profile;

import com.owse.fitnessportfolio.user.User;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService service;

    @PostMapping
    public ResponseEntity<Profile> saveProfile(
            @Valid @RequestBody ProfileRequest request,
            @AuthenticationPrincipal User user
    ) {
        return ResponseEntity.ok(service.saveOrUpdate(request, user));
    }

    @GetMapping
    public ResponseEntity<Profile> getProfile(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(service.getProfile(user));
    }
}
