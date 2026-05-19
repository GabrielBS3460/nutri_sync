package com.owse.fitnessportfolio.diet;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface DietPlanRepository extends JpaRepository<DietPlan, UUID> {
    List<DietPlan> findByUserIdOrderByCreatedAtDesc(UUID userId);
}
