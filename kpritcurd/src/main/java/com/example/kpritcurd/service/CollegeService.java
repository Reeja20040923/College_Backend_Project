package com.example.kpritcurd.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.kpritcurd.entity.College;
import com.example.kpritcurd.repository.clgRepo;

@Service
public class CollegeService {

	//insert,delete,retrieve,update
	@Autowired
	public clgRepo crepo;
	
	//inserting data
	public College addCollege(College clg) {
		return crepo.save(clg);
		
	}
	
	//getting the data from database
	public List<College> getCollege() {
		return crepo.findAll();
	}
	
	//delete the data from database
	public void deleteclg(long id) {
		crepo.deleteById(id);
	}
	
	//update data
		//update Employee set edept="HR" where eid=101;
		public College updateclg(College clg) {
			
			Long id=clg.getid();
			//getid-->userinput
			//findbyid-->db input
			College clg1=crepo.findById(id).get();
			clg1.setclgadmin(clg.getclgadmin());
			clg1.setclgname(clg.getclgname());
			clg1.setlocation(clg.getlocation());
			return crepo.save(clg);
	
}
}