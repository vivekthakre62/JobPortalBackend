package com.example.job.service;

import java.io.IOException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.job.entity.Resume;
import com.example.job.entity.User;
import com.example.job.repository.ResumeRepo;
import com.example.job.repository.UserRepo;

@Service
public class ResumeService {
 
 @Autowired
 private ResumeRepo resumeRepo;
 
 @Autowired
 private UserRepo userRepo;
 
 public ResumeService(ResumeRepo resumeRepo,UserRepo userRepo) {
	 this.resumeRepo=resumeRepo;
	 this.userRepo=userRepo;
 }
 
 public Resume addResume(MultipartFile file, String email) throws IOException {
	 String cleanEmail = email.split(",")[0].trim();
		User user = userRepo.findByEmail(cleanEmail)
		    .orElseThrow(() -> new RuntimeException("User not found with email: " + cleanEmail));
		Resume resume = new Resume();
		resume.setUser(user);
		resume.setFileName(file.getOriginalFilename());
		resume.setFileType(file.getContentType());
		resume.setData(file.getBytes());
		return resumeRepo.save(resume);
		
 }
 public Optional<Resume> getImageByUserId(Long userId) {
     return resumeRepo.findByUserId(userId);
 }
}
