package com.nt.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.Employee;

@RestController
@RequestMapping("/employee")
public class RestApi {
	
	
	Map<Long , Employee> map=new HashMap<Long, Employee>();
	
	@GetMapping
	public String getHello() {
		return "wecome to eclipse of coding";
	}
	
	@GetMapping("/get")
	public List<Employee> getAllEmployees(){
		
		return new ArrayList<Employee>(); 
	}
	@PostMapping("/create")
	public boolean createNewEmployee(@RequestBody Employee emp){
		map.put((long)emp.getEmpid(), emp);
		return true;
		
	}
	
	
	
	
	

}
