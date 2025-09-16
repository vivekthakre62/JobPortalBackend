package com.example.job.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.job.entity.Preference;
import com.example.job.entity.User;
import com.example.job.repository.PreferenceRepo;
import com.example.job.repository.UserRepo;

@Service
public class PreferenceService {

    private final PreferenceRepo preferenceRepo;
    private final UserRepo userRepo;

    public PreferenceService(PreferenceRepo preferenceRepo, UserRepo userRepo) {
        this.preferenceRepo = preferenceRepo;
        this.userRepo = userRepo;
    }

    // ✅ Save or Update Preference
    public Preference savePreference(Preference pref, Long userId) {
        User user = userRepo.findById(userId)
                            .orElseThrow(() -> new RuntimeException("User not found"));
        pref.setUser(user);
        return preferenceRepo.save(pref);
    }

    // ✅ Fetch Preference by userId
    public Optional<Preference> getPreferenceByUserId(Long userId) {
        return preferenceRepo.findByUserId(userId);
    }
}
