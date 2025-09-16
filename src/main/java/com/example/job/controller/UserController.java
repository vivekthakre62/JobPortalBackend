package com.example.job.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

import com.example.job.dto.LoginResponse;
import com.example.job.entity.User;
import com.example.job.repository.UserRepo;
import com.example.job.service.EmailService;
import com.example.job.service.OtpService;
import com.example.job.service.UserService;
import com.example.job.util.JwtUtil;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    private final OtpService otpService;
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;
    private final UserRepo userRepo;
    private final UserService userService;
    private final JwtUtil jwtUtil;

    public UserController(OtpService otpService, EmailService emailService,
                          PasswordEncoder passwordEncoder, UserRepo userRepo,
                          UserService userService, JwtUtil jwtUtil) {
        this.otpService = otpService;
        this.emailService = emailService;
        this.passwordEncoder = passwordEncoder;
        this.userRepo = userRepo;
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }
    
    
    @PostMapping("/send-otp")
    public ResponseEntity<String> sendOtp(@RequestParam String email) {
        String otp = otpService.otpGenerate(email);
        emailService.sendOtp(email, otp);
        return ResponseEntity.ok("OTP sent to " + email);
    }

    @PostMapping("/register")
    public ResponseEntity<LoginResponse> registerUser(@RequestBody User user, @RequestParam String otp) {
        // 1. OTP verify
        if (!otpService.verifyOtp(user.getEmail(), otp)) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(new LoginResponse("Invalid OTP. Registration failed.", null, null));
        }

        // 2. Password null/empty check
        if (user.getPassword() == null || user.getPassword().isBlank()) {
            return ResponseEntity.badRequest()
                    .body(new LoginResponse("Password cannot be empty", null, null));
        }

        // 3. Encode password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // 4. Save directly to DB
        User savedUser = userRepo.save(user);

        // 5. OTP clear
        otpService.clearOtp(user.getEmail());

        // 6. JWT token generate
        String token = jwtUtil.generateToken(savedUser.getEmail());

        // 7. Response return
        return ResponseEntity.ok(
                new LoginResponse("Registration successful!", savedUser, token)
        );
    }

  

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody User user) {
        try {
            LoginResponse loginResponse = userService.loginUser(
                    user.getEmail(),
                    user.getPassword(),
                    user.getRole()
            );
            return ResponseEntity.ok(loginResponse);
        } catch (Exception e) {
            return ResponseEntity
                    .badRequest()
                    .body(new LoginResponse(e.getMessage(), null,null));
        }
    }

    @GetMapping("/me")
    public ResponseEntity<User> getCurrentUser(Authentication authentication) {
        String email = authentication.getName();
        return userRepo.findByEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
}
