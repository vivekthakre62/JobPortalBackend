package com.example.job.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.job.entity.Educations;
import com.example.job.entity.User;

public interface EducationsRepo extends JpaRepository<Educations,Long> {
           Optional<Educations> findByUser(User user); 
}
