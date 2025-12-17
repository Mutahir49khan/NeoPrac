package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.EmployeeDTO;
import com.example.demo.entity.Employeee;
import com.example.demo.mapper.EmployeeMapper;
import com.example.demo.repository.EmpRepository;

@Service
public class EmployeeServiceimpl  implements EmployeeService{
	
	@Autowired 
	private EmpRepository repoo;

	@Override
	public EmployeeDTO createEmployee(EmployeeDTO empdto) {
		//calling Dto method 
	
		return EmployeeMapper.
				employeeToDto(repoo.save(EmployeeMapper.DtoToEmployee(empdto)));
	}

	@Override
	public List<Employeee> getAllEmployee() {
		  
	
				
		List<Employeee>	employee=	repoo.findAll();
		return employee;
	}

}
