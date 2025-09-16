package com.example.job.entity;

import java.util.List;


import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
@Entity
public class Skills {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @ElementCollection
	    private List<String> skills;  // Array/List form me skills

	    @OneToOne
	    @JoinColumn(name = "user_id")
	    private User user;

	    // ✅ No-args constructor
	    public Skills() {
	    }

	    // ✅ All-args constructor
	    public Skills(Long id, List<String> skills, User user) {
	        this.id = id;
	        this.skills = skills;
	        this.user = user;
	    }

	    // ✅ Getters and Setters
	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public List<String> getSkills() {
	        return skills;
	    }

	    public void setSkills(List<String> skills) {
	        this.skills = skills;
	    }

	    public User getUser() {
	        return user;
	    }

	    public void setUser(User user) {
	        this.user = user;
	    }
}

