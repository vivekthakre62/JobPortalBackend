package com.example.job.controller;

import java.io.IOException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.job.entity.Preference;
import com.example.job.service.PreferenceService;

@RestController
@RequestMapping("/api/preference")
@CrossOrigin(origins = "http://localhost:3000")
public class PreferenceController {

//	@Autowired
//	private PreferenceRepo preferenceRepo;
	
	@Autowired
	private PreferenceService preferenceService;
	
	
   @PostMapping("/save")
   public ResponseEntity<?> uploadPrefernce (@RequestBody Preference pref ,@RequestParam Long userId)throws IOException{
	   System.out.println("Received Locations: " + pref.getLocations());
	   Preference saved = preferenceService.savePreference( pref, userId);
		 return ResponseEntity.ok("Prefrence uploaded for user: " +saved.getId());
   }
   @GetMapping("/get")
   public ResponseEntity<?> getPreferenceByUserId(@RequestParam Long userId) {
       Optional<Preference> pref = preferenceService.getPreferenceByUserId(userId);
       if (pref.isPresent()) {
           return ResponseEntity.ok(pref.get());
       } else {
           return ResponseEntity.status(404).body("No preference found for userId: " + userId);
       }
   }
	
}
