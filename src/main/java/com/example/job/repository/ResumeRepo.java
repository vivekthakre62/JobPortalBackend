package com.example.job.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.job.entity.Resume;

public interface ResumeRepo extends JpaRepository<Resume, Long> {

	Optional<Resume> findByUserId(Long userId);
}
