package com.example.job.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="profile")
public class Profile {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dob;
    private String gender;
    private String location;
    private String collegeName;
    private String degree;
    
    // One-to-One with User
    @OneToOne
  @JoinColumn(name = "user_id", referencedColumnName = "id")
   private User user;

  public Profile() {
	  
  }
  public Profile(Long id,LocalDate dob,String gender,String location,String collegeName,String degree,User user) {
	  this.id=id;
	  this.dob=dob;
	  this.gender=gender;
	  this.location= location;
	  this.collegeName=collegeName;
	  this.degree=degree;
	  this.user=user;
  }
  public void setId(Long id) {
	  this.id=id;
  }
  public Long getId() {
	  return id;
  }
  public void setDob(LocalDate dob) {
	  this.dob=dob;
  }
  public LocalDate getDob() {
	  return dob;
  }
  public void setGender(String gender) {
	  this.gender=gender;
  }
  public String getGender() {
	  return gender;
  }
  public void setLocation(String location) {
	  this.location=location;
  }
  public String getLocation() {
	  return location;
  }
  public void setCollegeName(String collegeName) {
	  this.collegeName=collegeName;
  }
  public String getCollegeName() {
	  return collegeName;
  }
  public void setDegree(String degree) {
	  this.degree=degree;
  }
  public String getDegree() {
	  return degree;
  }
  public void setUser(User user) {
	  this.user=user;
  }
  public User getUser() {
	  return user;
  }
}
