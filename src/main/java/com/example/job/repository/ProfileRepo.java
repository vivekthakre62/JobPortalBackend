package com.example.job.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.example.job.entity.Profile;



	public interface ProfileRepo extends JpaRepository<Profile, Long> {

		Profile findByUserId(Long id);
	   
	}

