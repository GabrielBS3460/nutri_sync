export interface Profile {
  id?: string;
  age: number | null;
  gender: string;
  weight: number | null;
  height: number | null;
  activityLevel: string;
  goal: string;
}

export interface DishOption {
  description: string;
  calories: number;
  protein: number;
  carbs: number;
  fats: number;
}

export interface MealOption {
  mealName: string;
  options: DishOption[];
}

export interface DietPlan {
  totalCalories: number;
  proteinG: number;
  carbsG: number;
  fatsG: number;
  meals: MealOption[];
}

export interface AuthResponse {
  token: string;
}
