package com.example.job.controller;

import java.io.IOException;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.job.entity.ProfileImage;
import com.example.job.repository.ProfileImageRepo;
import com.example.job.service.ProfileImageService;

@RestController
@RequestMapping("/api/image")
@CrossOrigin(origins = "http://localhost:3000")
public class ProfileImageController {

	@Autowired
	ProfileImageRepo profileImageRepo;
	
	@Autowired
	ProfileImageService profileService;
	

	
	@PostMapping("/upload")
	public ResponseEntity<String> uploadImage(@RequestParam("file") MultipartFile file,
            @RequestParam("email") String email) throws IOException{
		 ProfileImage saved = profileService.uploadImage(file, email);
		 return ResponseEntity.ok("Profile image uploaded for user: " +saved.getId());
	}

	@GetMapping("/getImage")
	public ResponseEntity<Map<String,String>> getProfile(@RequestParam Long id) {
	    return profileImageRepo.findByUserId(id)
	        .map(image -> {
	            Map<String, String> response = new HashMap<>();
	            response.put("fileName", image.getFileName());
	            response.put("fileType", image.getFileType());
	            response.put("data", Base64.getEncoder().encodeToString(image.getData()));
	            return ResponseEntity.ok(response);
	        })
	        .orElseGet(() -> {
	            Map<String, String> error = new HashMap<>();
	            error.put("error", "Image not found with id: " + id);
	            return ResponseEntity.status(404).body(error);
	        });
	}

	
	}




