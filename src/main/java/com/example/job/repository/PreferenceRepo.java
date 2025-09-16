package com.example.job.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.job.entity.Preference;

@Repository
public interface PreferenceRepo extends JpaRepository<Preference, Long> {
	Optional<Preference> findByUserId(Long userId);
}

