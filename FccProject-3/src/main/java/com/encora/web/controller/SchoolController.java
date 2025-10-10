package com.encora.web.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.encora.web.model.School;
import com.encora.web.repository.SchoolRepository;

@RestController
public class SchoolController {
	
	private SchoolRepository schoolRepo;
	// create constructor for DI ..
	public SchoolController(SchoolRepository schoolRepo) {
		this.schoolRepo = schoolRepo;
	}
	
	
@PostMapping("/school")
public  School create(@RequestBody School school) {
	return schoolRepo.save(school); 
}

@GetMapping("/schools")
public List<School> findAll(){
	return schoolRepo.findAll(); 
}


}
