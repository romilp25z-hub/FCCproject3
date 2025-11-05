package com.encora.web.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.encora.web.model.School;
import com.encora.web.model.SchoolDTO;
import com.encora.web.repository.SchoolRepository;

@RestController
public class SchoolController {
	
	private SchoolRepository schoolRepo;
	// create constructor for DI ..
	public SchoolController(SchoolRepository schoolRepo) {
		this.schoolRepo = schoolRepo;
	}
	
	
//@PostMapping("/school")
//public  School create(@RequestBody School school) {
//	return schoolRepo.save(school); 
//}
//
//@GetMapping("/schools")
//public List<School> findAll(){
//	return schoolRepo.findAll(); 
//}

// dto implementation for
	//#80
@PostMapping("/school")
public  SchoolDTO create(@RequestBody SchoolDTO schoolDto) {
	var school=toSchool(schoolDto);
	var savedSchool=schoolRepo.save(school);
	return schoolDto;// although we can have method for converting school obj to responseDTO , but here we want same response at request so .. 
}
private School toSchool( SchoolDTO schoolDto) {
	return new School(schoolDto.name());
}

private SchoolDTO toSchoolDTO(School school) {
	return new SchoolDTO(school.getName());
}
//#80
//  return list of school dto 
@GetMapping("/schools")
public List<SchoolDTO> findAll(){
	return schoolRepo.findAll()// return a list of all schools
			.stream()// return the streamof school stream<school> 
			.map(this :: toSchoolDTO)// transformation for each element of stream<school> perform toSchoolDTO method and convert into Stream<SchoolDTO>
			.collect(Collectors.toList());
}


}
