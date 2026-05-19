package com.owse.fitnessportfolio.workout;

import com.owse.fitnessportfolio.user.User;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/workout")
@RequiredArgsConstructor
public class WorkoutController {

    private final WorkoutService service;

    @PostMapping
    public ResponseEntity<Workout> addWorkout(
            @Valid @RequestBody WorkoutRequest request,
            @AuthenticationPrincipal User user
    ) {
        return ResponseEntity.ok(service.addWorkout(request, user));
    }

    @GetMapping
    public ResponseEntity<List<Workout>> getWorkouts(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(service.getWorkouts(user));
    }
}
