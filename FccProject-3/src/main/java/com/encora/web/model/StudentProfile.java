package com.encora.web.model;

import org.hibernate.annotations.ManyToAny;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class StudentProfile {

	@Id
	@GeneratedValue
	private  Integer Id;
	
	private String bio;
	
	@OneToOne
	@JoinColumn(name="student_id")// this will be added as field when we run the app as FK of table student with PK id ...
	private Student student;
	
	public Integer getId() {
		return Id;
	}

	public void setId(Integer id) {
		Id = id;
	}

	public String getBio() {
		return bio;
	}

	public void setBio(String bio) {
		this.bio = bio;
	}
	
	public StudentProfile() {
		// TODO Auto-generated constructor stub
	}

	public StudentProfile(Integer id, String bio) {
		super();
		Id = id;
		this.bio = bio;
	}
	
	
	
}
