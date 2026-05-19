package com.owse.fitnessportfolio.ai;

import java.util.List;

public record DietAiResponse(
    Integer totalCalories,
    Integer proteinG,
    Integer carbsG,
    Integer fatsG,
    List<MealOption> meals
) {
    public record MealOption(
        String mealName,
        List<DishOption> options
    ) {}

    public record DishOption(
        String description,
        Integer calories,
        Integer protein,
        Integer carbs,
        Integer fats
    ) {}
}
