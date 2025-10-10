package com.encora.web.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;

@Entity
public class School {

	
	@Id
	@GeneratedValue
	private Integer Id;
	
	private String name;

	
	//  for oneToMany for student and school
	@OneToMany(
			mappedBy = "school"
			)
	@JsonManagedReference 
	private List<Student> students;
	
	
	public List<Student> getStudents() {
		return students;
	}

	public void setStudents(List<Student> students) {
		this.students = students;
	}

	public Integer getId() {
		return Id;
	}

	public void setId(Integer id) {
		Id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public School() {
		// TODO Auto-generated constructor stub
	}

	public School(Integer id, String name) {
		super();
		Id = id;
		this.name = name;
	}
	
	
}
