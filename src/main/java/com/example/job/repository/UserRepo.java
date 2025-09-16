package com.example.job.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.job.entity.User;

public interface UserRepo extends JpaRepository<User, Long> {
    // Custom query example
    Optional<User> findByEmail(String email);
   
}
