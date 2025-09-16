package com.example.job.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.job.entity.Skills;
import com.example.job.entity.User;
import com.example.job.repository.SkillsRepo;
import com.example.job.repository.UserRepo;

@Service
public class SkillsService {

	

	    @Autowired
	    private SkillsRepo skillSetRepo;

	    @Autowired
	    private UserRepo userRepo;

	    public Skills saveSkills(Skills skillSet, Long userId) {
	        User user = userRepo.findById(userId)
	                .orElseThrow(() -> new RuntimeException("User not found"));
	        skillSet.setUser(user);

	        // Agar user ke skills already hai → update
	        Optional<Skills> existing = skillSetRepo.findByUserId(userId);
	        if (existing.isPresent()) {
	            Skills old = existing.get();
	            if (skillSet.getSkills() != null && !skillSet.getSkills().isEmpty()) {
	                old.setSkills(skillSet.getSkills());
	            }
	            return skillSetRepo.save(old);
	        }


	        return skillSetRepo.save(skillSet);
	    }

	    public Optional<Skills> getSkills(Long userId) {
	        return skillSetRepo.findByUserId(userId);
	    }
	}


