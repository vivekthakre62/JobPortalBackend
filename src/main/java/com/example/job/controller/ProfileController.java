package com.example.job.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.job.entity.Profile;
import com.example.job.repository.ProfileRepo;
import com.example.job.service.ProfileService;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "http://localhost:3000")

public class ProfileController {
	
	   
    @Autowired
    private ProfileService profileService;
    
    @Autowired 
    private ProfileRepo profileRepo;

	 @PostMapping("/setprofile")
	   public ResponseEntity<Profile> createProfile(@RequestBody Profile profile,@RequestParam String email) 
	    {
	        Profile saved = profileService.saveProfile(profile,email);
	        return ResponseEntity.ok(saved);
	    }
	    @GetMapping("/getprofile")
	    public ResponseEntity<Profile> getProfile(@RequestParam Long id) {
	    	 Profile profile = profileRepo.findByUserId(id);
	         return ResponseEntity.ok(profile);
	    }
}
