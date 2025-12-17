package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.EmployeeDTO;
import com.example.demo.entity.Employeee;
import com.example.demo.service.EmployeeService;

@RestController
@RequestMapping ("api/employee")
@CrossOrigin("*")
public class EmpController {
	@Autowired
	private EmployeeService service;
	
	@PostMapping("/save")
    public ResponseEntity<EmployeeDTO> createEmployee(@RequestBody EmployeeDTO empdto) {
        
        // 1. Call the service once and store the result
        EmployeeDTO createdEmployee = service.createEmployee(empdto);
        
        // 2. Return the result correctly with the HTTP status
        return new ResponseEntity<>(createdEmployee, HttpStatus.CREATED);
    }
	   
	   @GetMapping("/getAll")
	  public List<Employeee> getAllEmoloyees(){
		   //to see the object 
		   service.getAllEmployee().stream().forEach(System.out::println);
		   return service.getAllEmployee();
	  }
 
}
