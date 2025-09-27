package com.example.kpritcurd.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.kpritcurd.entity.College;
import com.example.kpritcurd.service.CollegeService;

//controller class communicates with postman
//execution flow
//postman->controller->service->repository->database
@RestController
//@CrossOrigin(allowedHeaders="*",origins="*")
@CrossOrigin(origins = "http://localhost:8081")


public class CollegeController {

	@Autowired
	public CollegeService cser;
	
	//insert
	@PostMapping("/addclg")
	public College addClg(@RequestBody College clg) {
		return cser.addCollege(clg);
	}
	
	
	//Get
		@GetMapping("/getclg")
		public List<College> getClg() {
			return cser.getCollege();
		}
	
		//delete
				@DeleteMapping("/deleteclg/{id}")
				public void deleteClg(@PathVariable long id) {
					 cser.deleteclg(id);
				}
				
				@PutMapping("/updateemp")
				  public College updateClg(@RequestBody College clg) {
					
					return cser.updateclg(clg);
	
}
				
}
