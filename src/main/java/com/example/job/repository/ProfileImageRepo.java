package com.example.job.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.job.entity.ProfileImage;



public interface ProfileImageRepo extends JpaRepository<ProfileImage, Long> {
	Optional<ProfileImage> findByUserId(Long userId);
}