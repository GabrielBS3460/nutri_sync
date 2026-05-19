package com.owse.fitnessportfolio.diet;

import com.owse.fitnessportfolio.ai.AiService;
import com.owse.fitnessportfolio.ai.DietAiResponse;
import com.owse.fitnessportfolio.profile.ProfileService;
import com.owse.fitnessportfolio.user.User;
import com.owse.fitnessportfolio.workout.WorkoutService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/diet")
@RequiredArgsConstructor
public class AiDietController {

    private final AiService aiService;
    private final ProfileService profileService;
    private final WorkoutService workoutService;

    @PostMapping("/generate")
    public ResponseEntity<DietAiResponse> generateDiet(@AuthenticationPrincipal User user) {
        var profile = profileService.getProfile(user);
        var workouts = workoutService.getWorkouts(user);
        
        return ResponseEntity.ok(aiService.generateDietPlan(user, profile, workouts));
    }
}
