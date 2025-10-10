package com.encora.web.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name="t_Student")
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	Integer id;
	
	
	//to change the name of teh column..., length or size of data_type   
	@Column(name="c_name", length=20)
	String firstName;
	
	String lastName;
	
	
	// to make email field unique ...
	@Column(unique = true)
	String email;
	int age;
	
	//  insertable=false ==>  cant insert value 
//	@Column(
//			unique = true, updatable = false // default it is true
//			
//			)
//	String some_Col;
	
	
	
	// creating one to one relation between student and studenprofile , 
	// by creating a obj or field of type studentProdile .. and make it 
	@OneToOne(
			mappedBy = "student",
			cascade = CascadeType.ALL // if student is deleted the student profile will be deleted also .. and accordingely 
			)
	private StudentProfile studentProfile;
	
	
	
	@ManyToOne
	@JoinColumn(name="school_id")
	@JsonBackReference
	private School school;

	
	
	public StudentProfile getStudentProfile() {
		return studentProfile;
	}

	public void setStudentProfile(StudentProfile studentProfile) {
		this.studentProfile = studentProfile;
	}

	public School getSchool() {
		return school;
	}

	public void setSchool(School school) {
		this.school = school;
	}

	public Student() {
		// TODO Auto-generated constructor stub
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public Student(Integer id, String firstName, String lastName, String email, int age) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.age = age;
	}
	
	

}
