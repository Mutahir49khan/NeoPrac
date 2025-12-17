package com.example.demo.mapper;

import com.example.demo.dto.EmployeeDTO;
import com.example.demo.entity.Employeee;

public class EmployeeMapper {
	
	
	public  static EmployeeDTO employeeToDto(Employeee e)
	{
		
		return new EmployeeDTO(e.getId(),
				        e.getFirst_name(),
				        e.getLast_name(),
				        e.getEmailid())	;
				
	}
    
	
	
	public  static Employeee DtoToEmployee(EmployeeDTO e)
	{
		
		return new Employeee(e.getId(),
				e.getFirstname(),
				e.getLastname(),
				e.getEmail());	
		 
	}

	
	
}
