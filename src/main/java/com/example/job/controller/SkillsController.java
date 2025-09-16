package com.example.job.controller;

import com.example.job.entity.Skills;
import com.example.job.service.SkillsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/skills")
@CrossOrigin(origins = "http://localhost:3000")
public class SkillsController {

    @Autowired
    private SkillsService skillSetService;

    // Save / Update skills
    @PostMapping("/save")
    public ResponseEntity<?> saveSkills(
            @RequestBody Skills skillSet,
            @RequestParam Long userId) {
        return ResponseEntity.ok(skillSetService.saveSkills(skillSet, userId));
    }

    // Get skills
    @GetMapping("/get")
    public ResponseEntity<?> getSkills(@RequestParam Long userId) {
        Optional<Skills> skills = skillSetService.getSkills(userId);
        return skills.<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(404).body("No skills found"));
    }
}
