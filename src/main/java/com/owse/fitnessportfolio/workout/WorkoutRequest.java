package com.owse.fitnessportfolio.workout;

import jakarta.validation.constraints.*;

public record WorkoutRequest(
    @NotBlank String type,
    @NotNull @Min(1) @Max(7) Integer frequencyWeek,
    @NotNull @Min(1) Integer durationMinutes
) {}
