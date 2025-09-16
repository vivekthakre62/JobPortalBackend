package com.example.job.controller;

import com.example.job.entity.Education;
import com.example.job.entity.Educations;
import com.example.job.service.EducationsService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000") 
@RequestMapping("/api/education")
public class EducationController {

    private final EducationsService educationService;

    public EducationController(EducationsService educationService) {
        this.educationService = educationService;
    }

    // ✅ Save or update multiple educations
    @PostMapping("/add")
    public Educations addEducations(@RequestParam String email, @RequestBody List<Education> educations) {
        return educationService.saveEducations(email, educations);
    }

    // ✅ Get all educations for a user
    @GetMapping("/get")
    public List<Education> getEducations(@RequestParam String email) {
        return educationService.getEducations(email);
    }
}
