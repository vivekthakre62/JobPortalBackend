package com.example.job.service;

import com.example.job.dto.LoginResponse;
import com.example.job.entity.User;
import com.example.job.repository.UserRepo;
import com.example.job.util.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public UserService(UserRepo userRepo, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public LoginResponse loginUser(String email, String password, String role) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        

        if (!passwordEncoder.matches(password, user.getPassword())) {
        	return new LoginResponse("password is not matched!",null,null);
        }

        if (role != null && !role.equalsIgnoreCase(user.getRole())) {
            return new LoginResponse("role is not selected!",null,null);
        }

        String token = jwtUtil.generateToken(user.getEmail());

        return new LoginResponse("Login successful!", user, token);
    }
}
