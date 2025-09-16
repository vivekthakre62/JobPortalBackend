package com.example.job.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.job.entity.Education;

public interface EducationRepo extends JpaRepository<Education, Long> {

}
