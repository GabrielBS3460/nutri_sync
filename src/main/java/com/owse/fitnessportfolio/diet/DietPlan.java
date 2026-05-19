package com.owse.fitnessportfolio.diet;

import com.owse.fitnessportfolio.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "diet_plans")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DietPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "total_calories")
    private Integer totalCalories;

    @Column(name = "protein_g")
    private Integer proteinG;

    @Column(name = "carbs_g")
    private Integer carbsG;

    @Column(name = "fats_g")
    private Integer fatsG;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
