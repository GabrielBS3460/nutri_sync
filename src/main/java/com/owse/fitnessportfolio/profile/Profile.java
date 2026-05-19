package com.owse.fitnessportfolio.profile;

import com.owse.fitnessportfolio.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "profiles")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private Integer age;

    private BigDecimal weight;

    private BigDecimal height;

    private String gender;

    @Column(name = "activity_level")
    private String activityLevel;

    private String goal;
}
