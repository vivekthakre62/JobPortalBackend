package com.example.job.service;

import java.io.IOException;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.job.entity.ProfileImage;
import com.example.job.entity.User;
import com.example.job.repository.ProfileImageRepo;
import com.example.job.repository.UserRepo;

@Service
public class ProfileImageService {

	
	 private final ProfileImageRepo imageRepository;
	 private final UserRepo userRepo;
	
	 
	    public ProfileImageService(ProfileImageRepo imageRepository,UserRepo userRepo) {
	        this.imageRepository = imageRepository;
	        this.userRepo=userRepo;
	    }

	    public ProfileImage uploadImage(MultipartFile file, String email) throws IOException {
	    	String cleanEmail = email.split(",")[0].trim();
			User user = userRepo.findByEmail(cleanEmail)
			    .orElseThrow(() -> new RuntimeException("User not found with email: " + cleanEmail));
	    	ProfileImage image = new ProfileImage();
	     
	        image.setUser(user);
	        image.setFileName(file.getOriginalFilename());
	        image.setFileType(file.getContentType());
	        image.setData(file.getBytes());
	        return imageRepository.save(image);
	    }

	    public Optional<ProfileImage> getImageByUserId(Long userId) {
	        return imageRepository.findByUserId(userId);
	    }

}
