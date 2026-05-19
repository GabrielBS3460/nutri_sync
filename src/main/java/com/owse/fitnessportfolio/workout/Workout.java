package com.owse.fitnessportfolio.workout;

import com.owse.fitnessportfolio.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "workouts")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Workout {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private String type;

    @Column(name = "frequency_week")
    private Integer frequencyWeek;

    @Column(name = "duration_minutes")
    private Integer durationMinutes;
}
