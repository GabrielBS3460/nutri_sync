package com.owse.fitnessportfolio.profile;

import com.owse.fitnessportfolio.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final ProfileRepository repository;

    @Transactional
    public Profile saveOrUpdate(ProfileRequest request, User user) {
        var profile = repository.findByUserId(user.getId())
                .orElse(new Profile());

        profile.setUser(user);
        profile.setAge(request.age());
        profile.setWeight(request.weight());
        profile.setHeight(request.height());
        profile.setGender(request.gender());
        profile.setActivityLevel(request.activityLevel());
        profile.setGoal(request.goal());

        return repository.save(profile);
    }

    public Profile getProfile(User user) {
        return repository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Perfil não encontrado"));
    }
}
