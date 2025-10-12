package com.encora.web.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.encora.web.model.School;
import com.encora.web.model.Student;
import com.encora.web.model.Student_DTO;
import com.encora.web.repository.StudentRepository;
@org.springframework.web.bind.annotation.RestController
@RequestMapping("/api/testing")
public class RestController {
	
	private final StudentRepository studentRepo;
	public RestController(StudentRepository studentRepo) {
		// TODO Auto-generated constructor stub
		this.studentRepo=studentRepo;
	}
	
	//	initally  ,  
//	@PostMapping("/student")
//	public Student handelPost( @RequestBody Student student) {
//		return studentRepo.save(student);
//	}
	// now i will be using to set data and get data useing DTO ,,
	@PostMapping("/student")
	public Student handelPost( @RequestBody Student_DTO studentDto) {
		// but in repo we need to pass student object not dto 
		// make dto to student   see method below
		
		var student=toStudent(studentDto);
		return studentRepo.save(student);
	}
	
	private Student toStudent(Student_DTO Dto) {
		var std=new Student();
		std.setFirstName(Dto.firstName());
		std.setEmail(Dto.email());
		std.setLastName(Dto.lastName());
		// how to set school id for student from schoolId from dto....
		var school=new School();
		school.setId(Dto.schoolId());
		
		// set school for studnent
		std.setSchool(school);
		return std;
		
	}
	
	@GetMapping("/students")
	public List<Student> findAllStudent(){
		return  studentRepo.findAll();
	}
	
	@GetMapping("/student/{studentId}")
	public Student findStudentById(@PathVariable("studentId") int Id){
		return  studentRepo.findById(Id).orElse(new Student());
	}
	
	
//	but findStudentByName is not there so we have to define them in repository explictely... IMP convention to write any method ...  1. in only one value is returned "findBy___"  ,  2.  if a list need to be returned so "findAllBy__"... THEN specify the column name from entity java class  that you want to use as filter 
	@GetMapping("/student/search/{student-name}")
	public List<Student> findStudentByName(@PathVariable("student-name") String name){
		return  studentRepo.findAllByFirstNameContaining(name);
	}
	
	
	//delete 
	
	@DeleteMapping("/student/{student-id}")
	@ResponseStatus(HttpStatus.OK)
	public void delete(@PathVariable("student-id") int Id) {
		studentRepo.deleteById(Id);
	}
	
	
	
}

