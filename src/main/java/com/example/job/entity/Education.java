package com.example.job.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="education")
public class Education {
	
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	 
	 private String level;
	 private String institute;
	 private String board;
	 private String year;
	 private String score;
	 
	 @ManyToOne
	    @JoinColumn(name = "educations_table_id", referencedColumnName = "id")
	    @JsonBackReference // ✅ prevents infinite recursion
	    private Educations education;
	 public Education() {}

	    // ✅ Parameterized Constructor
	    public Education(String level, String institute, String board, String year, String score, Educations education) {
	        this.level = level;
	        this.institute = institute;
	        this.board = board;
	        this.year = year;
	        this.score = score;
	        this.education = education;
	    }

	    // ✅ Getters & Setters
	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public String getLevel() {
	        return level;
	    }

	    public void setLevel(String level) {
	        this.level = level;
	    }

	    public String getInstitute() {
	        return institute;
	    }

	    public void setInstitute(String institute) {
	        this.institute = institute;
	    }

	    public String getBoard() {
	        return board;
	    }

	    public void setBoard(String board) {
	        this.board = board;
	    }

	    public String getYear() {
	        return year;
	    }

	    public void setYear(String year) {
	        this.year = year;
	    }

	    public String getScore() {
	        return score;
	    }

	    public void setScore(String score) {
	        this.score = score;
	    }

	    public Educations getEducation() {
	        return education;
	    }

	    public void setEducation(Educations education) {
	        this.education = education;
	    }

}
