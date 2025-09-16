package com.example.job.service;


import org.springframework.stereotype.Service;

import com.example.job.entity.Profile;
import com.example.job.entity.User;
import com.example.job.repository.ProfileRepo;
import com.example.job.repository.UserRepo;

@Service
public class ProfileService {
   

	private  ProfileRepo profileRepo;

	private  UserRepo userRepo;
	
	public ProfileService(ProfileRepo profileRepo,UserRepo userRepo) {
		this.profileRepo=profileRepo;
		this.userRepo=userRepo;
	}
	public Profile saveProfile(Profile profile,String email) {
		
		User user = userRepo.findByEmail(email)
				.orElseThrow(()->new RuntimeException("User not found with email: "+email));
		
		profile.setUser(user);
		user.setProfile(profile);
		
		return profileRepo.save(profile);
	}
	public Profile getImage(Long id) {
	    return  profileRepo.findByUserId(id);
	}
}
