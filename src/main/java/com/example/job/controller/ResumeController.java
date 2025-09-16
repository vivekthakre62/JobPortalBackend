package com.example.job.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.job.entity.Resume;
import com.example.job.repository.ResumeRepo;
import com.example.job.service.ResumeService;

@RestController
@RequestMapping("/api/resume")
@CrossOrigin(origins = "http://localhost:3000")
public class ResumeController {
@Autowired
private ResumeRepo resumeRepo;
@Autowired
private ResumeService resumeService;

  @PostMapping("/upload")
  public ResponseEntity<String> uploadResume(@RequestParam("file") MultipartFile file,
            @RequestParam("email") String email) throws IOException{
	     Resume save = resumeService.addResume(file, email);
	     return ResponseEntity.ok("Profile image uploaded for user: " +save.getId());
  }
//	@GetMapping("/show")
//	public ResponseEntity<Map<String,String>> getProfile(@RequestParam Long id) {
//	    return resumeRepo.findByUserId(id)
//	        .map(image -> {
//	            Map<String, String> response = new HashMap<>();
//	            response.put("fileName", image.getFileName());
//	            response.put("fileType", image.getFileType());
//	            response.put("data", Base64.getEncoder().encodeToString(image.getData()));
//	            return ResponseEntity.ok(response);
//	        })
//	        .orElseGet(() -> {
//	            Map<String, String> error = new HashMap<>();
//	            error.put("error", "Image not found with id: " + id);
//	            return ResponseEntity.status(404).body(error);
//	        });
//	}


  @GetMapping("/show")
  public ResponseEntity<byte[]> getResume(@RequestParam("id") Long id) {
      Resume resume = resumeRepo.findByUserId(id)
              .orElseThrow(() -> new RuntimeException("Resume not found"));

      return ResponseEntity.ok()
              .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resume.getFileName() + "\"")
              .contentType(MediaType.parseMediaType(resume.getFileType()))
              .body(resume.getData());  // resume.getData() is byte[]
  }

}
