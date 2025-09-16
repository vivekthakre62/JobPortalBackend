package com.example.job.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="educations_table")
public class Educations {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @OneToOne
	    @JoinColumn(name = "user_id")
	    private User user;
	    
	    @OneToMany(mappedBy = "education", cascade = CascadeType.ALL, orphanRemoval = true)
	    @JsonManagedReference // ✅ prevents infinite recursion
	    private List<Education> education = new ArrayList<>();
	   
	    public Educations() {}
	    
	    public Educations(User user) {
	    	this.user=user;
	    }

	    // ✅ Parameterized Constructor
	    public Educations(User user, List<Education> education) {
	        this.user = user;
	        this.education = education;
	    }

	    // ✅ Getters & Setters
	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public User getUser() {
	        return user;
	    }

	    public void setUser(User user) {
	        this.user = user;
	    }

	    public List<Education> getEducation() {
	        return education;
	    }

	    public void setEducation(List<Education> education) {
	        this.education = education;
	    }

	    // ✅ Helper method to add single education
	    public void addEducation(Education edu) {
	        education.add(edu);
	        edu.setEducation(this);
	    }

	    // ✅ Helper method to remove single education
	    public void removeEducation(Education edu) {
	        education.remove(edu);
	        edu.setEducation(null);
	    }

}
