package com.owse.fitnessportfolio.workout;

import com.owse.fitnessportfolio.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkoutService {

    private final WorkoutRepository repository;

    @Transactional
    public Workout addWorkout(WorkoutRequest request, User user) {
        var workout = Workout.builder()
                .user(user)
                .type(request.type())
                .frequencyWeek(request.frequencyWeek())
                .durationMinutes(request.durationMinutes())
                .build();
        return repository.save(workout);
    }

    public List<Workout> getWorkouts(User user) {
        return repository.findByUserId(user.getId());
    }
}
