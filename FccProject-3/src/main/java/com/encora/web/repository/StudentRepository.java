package com.encora.web.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.encora.web.model.Student;

public interface  StudentRepository extends JpaRepository<Student, Integer>{
	// adding  conatining at last  will return all the name with "name"
	public List<Student> findAllByFirstNameContaining(String name);
}
