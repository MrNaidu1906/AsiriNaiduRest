package com.Sathya.restapi.RestApi.Project.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Sathya.restapi.RestApi.Project.excption.Employeenotfountexception;
import com.Sathya.restapi.RestApi.Project.models.Employee;
import com.Sathya.restapi.RestApi.Project.repository.EmployeeRepository;





@Service

public class EmployeeService {
	
	@Autowired
	EmployeeRepository employeeRepository;

	public Employee SaveEmployee(Employee employee) {
		
		//Department HR Developer Tester
		if(!employee.getDepartment().equalsIgnoreCase("Hr") && !employee.getDepartment().equalsIgnoreCase("Dev") && 
				!employee.getDepartment().equalsIgnoreCase("Tester"))
		{
			throw new RuntimeException("Dept is not here");
		}
		
		
		//Starting Letter is Capital
		String dept = employee.getDepartment();
		String formattedString = dept.substring(0, 1).toUpperCase()  
		                        + dept.substring(1).toLowerCase();  
		employee.setDepartment(formattedString);


		
		//Salary > 30K bonus 10%
		double bonus = 0;
		if (employee.getSalary() > 30000) {
		    bonus = employee.getSalary() * 0.10;  
		    employee.setSalary(employee.getSalary() + bonus); 
		}
		
		
		// Male or Female
		if(employee.getGender().equalsIgnoreCase("male") || employee.getGender().equalsIgnoreCase("female"))
		{
			employee.setGender(employee.getGender().substring(0,1).toUpperCase());
		}

		 
	
		
		
		Employee employees = employeeRepository.save(employee);
		return employees;
		
		
		
	}

	public List<Employee> getAllEmployees() {
		List<Employee> employees = employeeRepository.findAll();
		
		return employees;
	}
	
	public void deleteEmployeeByid(Long id) {
		if(employeeRepository.existsById(id)) {
			employeeRepository.deleteById(id);
		}
		
		else {
			throw new RuntimeException("The data is not present");
		}
	}

	public Employee updateEmployeeById(Long id, Employee updateEmployeeDetails) {
		
		//based on  id get existing value
          Optional<Employee> optionalEmployee = employeeRepository.findById(id);
          Employee existingemp = optionalEmployee.orElseThrow(() -> new Employeenotfountexception("Employee not found" + id));
          
        //update the existing employee with new update details  
          
          existingemp.setName(updateEmployeeDetails.getName());
          existingemp.setSalary(updateEmployeeDetails.getSalary());
          existingemp.setDepartment(updateEmployeeDetails.getDepartment());
          existingemp.setGender(updateEmployeeDetails.getGender());
          
          //save the updated data
         return employeeRepository.save(existingemp);
          
		
	}

	public Employee getId(Long id) {
		
		Optional<Employee> optionalEmp = employeeRepository.findById(id);
		 return optionalEmp.orElseThrow(() -> new Employeenotfountexception("the map with"+id+"not available"));
		 
		
	}

	public Employee updateEmployeeById(Long id, Map<String, Object> updateSpecidetails) {
		Optional<Employee> optionemployee = employeeRepository.findById(id);
	Employee existingEmp = optionemployee . orElseThrow(() -> new Employeenotfountexception( "emp not found with given id"));
	        updateSpecidetails.forEach((K,v) ->{
	        	switch (K) {
				case "name": existingEmp.setName((String) v);
				                break;
				case "salary":  existingEmp.setSalary((Double) v);
				                break;
			    case "department": existingEmp.setDepartment((String) v);
				                break;
			    case "General":  existingEmp.setGender((String) v);
			                   break;
			   default: throw new IllegalArgumentException("Ausumens is illegues");
	        	}
	        	
			
	        }
	        	
	        		);  
	   return employeeRepository.save(existingEmp);    
	}

	public List<Employee> SaveEmployee(List<Employee> employees) {
		List<Employee>employee= employeeRepository.saveAll(employees);
		return employee;
		
	
	}

	public Long AllCount() {
		long employee = employeeRepository.count();
		
		return employee;
		
	}

	public void deleteAllEmp() {
		
		      employeeRepository.deleteAll();
	}

	
	}  	
	


	


	        	
	

	
		
