package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.EmployeeDTO;
import com.example.demo.entity.Employeee;

public interface EmployeeService {
	
	EmployeeDTO createEmployee(EmployeeDTO e);
	List<Employeee> getAllEmployee();
	

}
