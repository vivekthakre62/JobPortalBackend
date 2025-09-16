package com.example.job.service;

import com.example.job.entity.Languages;
import com.example.job.entity.User;
import com.example.job.repository.LanguageRepo;
import com.example.job.repository.UserRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LanguageService {

    @Autowired
    private LanguageRepo languageRepo;

    @Autowired
    private UserRepo userRepo;

    public Languages saveLanguage(Languages language, Long userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        language.setUser(user);

        Optional<Languages> existing = languageRepo.findByUserId(userId);
        if (existing.isPresent()) {
            Languages old = existing.get();

            // ✅ Purani list clear karke nayi list add karo
            if (language.getLanguages() != null && !language.getLanguages().isEmpty()) {
                if (old.getLanguages() == null) {
                    old.setLanguages(language.getLanguages());
                } else {
                    old.getLanguages().clear();
                    old.getLanguages().addAll(language.getLanguages());
                }
            }

            return languageRepo.save(old);
        }

        return languageRepo.save(language);
    }

    public Optional<Languages> getLanguage(Long userId) {
        return languageRepo.findByUserId(userId);
    }
}
