package com.example.job.controller;

import com.example.job.entity.Languages;
import com.example.job.service.LanguageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;


@RestController
@RequestMapping("/api/languages")
@CrossOrigin(origins = "http://localhost:3000") 
public class LanguageController {

    @Autowired
    private LanguageService languageService;

    // ✅ Save languages
    @PostMapping("/save")
    public String saveLanguages(@RequestParam Long userId, @RequestBody Languages languages) {
        languageService.saveLanguage( languages,userId);
        return "Languages saved successfully!";
    }

    // ✅ Get languages
    @GetMapping("/get")
    public List<String> getLanguages(@RequestParam Long userId) {
        return languageService.getLanguage(userId)
                .map(Languages::getLanguages)
                .orElse(Collections.emptyList());
    }

}
