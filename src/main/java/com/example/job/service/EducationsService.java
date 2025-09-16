package com.example.job.service;

import com.example.job.entity.Education;
import com.example.job.entity.Educations;
import com.example.job.entity.User;
import com.example.job.repository.EducationsRepo;
import com.example.job.repository.UserRepo;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EducationsService {

    private final EducationsRepo educationsRepo;
    
    private final UserRepo userRepo;

    public EducationsService(EducationsRepo educationsRepo, UserRepo userRepo) {
        this.educationsRepo = educationsRepo;
        this.userRepo = userRepo;
    }

    // ✅ Add or update multiple educations for a user
    public Educations saveEducations(String email, List<Education> educationsList) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Optional<Educations> existing = educationsRepo.findByUser(user);

        Educations educations = existing.orElse(new Educations(user));

       
        educations.getEducation().clear();

        for (Education edu : educationsList) {
            educations.addEducation(edu);
        }

        return educationsRepo.save(educations);
    }

    // ✅ Get all educations of a user
    public List<Education> getEducations(String email) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return educationsRepo.findByUser(user)
                .map(Educations::getEducation)
                .orElse(List.of());
    }
}
