package com.owse.fitnessportfolio.profile;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProfileRequest(
    @NotNull @Min(1) @Max(120) Integer age,
    @NotNull @DecimalMin("30.0") BigDecimal weight,
    @NotNull @DecimalMin("100.0") BigDecimal height,
    @NotBlank String gender,
    @NotBlank String activityLevel,
    @NotBlank String goal
) {}
