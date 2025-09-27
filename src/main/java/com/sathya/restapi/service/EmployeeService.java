package com.sathya.restapi.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.sathya.restapi.exception.EmployeeNotFoundException;
import com.sathya.restapi.exception.IllegalDepartmentArgumentException;
import com.sathya.restapi.models.Employee;
import com.sathya.restapi.repository.EmployeeRepository;

@Service

public class EmployeeService {
	@Autowired
	EmployeeRepository employeeRepository;

	public Employee SaveEmployeeData(Employee employee) {
		
		// 1. Department validation
        String dept = employee.getDepartment();
        if (!(dept.equals("HR") || dept.equals("Developer") || dept.equals("Tester"))) {
            throw new IllegalDepartmentArgumentException("Dept is not valid");
        }
        
     

        // 2. Department first letter capital check
        if (!Character.isUpperCase(dept.charAt(0))) {
            throw new IllegalDepartmentArgumentException("Dept must start with capital letter");
        }
    
        
        // 3. Salary rules
        double salary = employee.getSalary();

        // Bonus 10% if salary > 30,000
        if (salary > 30000) {
            salary += salary * 0.10;
        }

        // Deduct PF (5%)
        double pf = salary * 0.05;
        salary -= pf;

        // Deduct Tax (30%)
        double tax = salary * 0.30;
        salary -= tax;

        employee.setSalary(salary);
        
        
     // 4. Gender check (M / F)
        String gender = employee.getGender();
        if (!(gender.equalsIgnoreCase("M") || gender.equalsIgnoreCase("F"))) {
            throw new RuntimeException("Gender must be M or F");
        }
        employee.setGender(gender.toUpperCase());
		
		
		
		return employeeRepository.save(employee);
		
		
		
		
	}

	public List<Employee> getallEmp() {
		List<Employee> employees=employeeRepository.findAll();
		return employees;
	}


	public Employee getEmp(Long id) {
		Optional<Employee> optionalEmp=employeeRepository.findById(id);
		return optionalEmp.orElseThrow(()->new EmployeeNotFoundException("The employee with "+id+"is not available"));
		
	}

	
	public void DeleteEmp(Long id) {
		if(employeeRepository.existsById(id)) 
		{
			employeeRepository.deleteById(id);
			
		}
		else {
			throw new EmployeeNotFoundException("Employee id"+id+"is not available");
		}
	}


	public Employee updateEmployee(Long id,Employee updateEmployeeDetails) {
		Optional<Employee> optEmp=employeeRepository.findById(id);
		Employee existingEmp= optEmp.orElseThrow(()->new EmployeeNotFoundException("The employee with "+id+"is not available"));
		
		existingEmp.setName(updateEmployeeDetails.getName());
		existingEmp.setDepartment(updateEmployeeDetails.getDepartment());
		existingEmp.setGender(updateEmployeeDetails.getGender());
		existingEmp.setSalary(updateEmployeeDetails.getSalary());
		
		return employeeRepository.save(existingEmp);
		
		
	}

	public Employee updateSpecificEmployee(Long id, Map<String, Object> updateEmployeeDetails) {
		Optional<Employee> optEmp=employeeRepository.findById(id);
		Employee existedEmp= optEmp.orElseThrow(()->new EmployeeNotFoundException("The employee with "+id+"is not available"));
		
		updateEmployeeDetails.forEach((k,v)->
		{
			switch(k)
			{
			case "name":existedEmp.setName((String)v);
			            break;
			case "department":existedEmp.setDepartment((String)v);
                           break;
			case "salary":existedEmp.setSalary((Double)v);
                           break;
			case "gender":existedEmp.setGender((String)v);
                           break;
            default:
            	throw new IllegalArgumentException("Arugument is not correct");
			}
		});
		return employeeRepository.save(existedEmp);
	}

	public List<Employee> saveEmp(List<Employee> empData) {
	    List<Employee> employee=employeeRepository.saveAll(empData);
	    return employee;
	    
		
	}

	public Long empCount() {
		Long count=employeeRepository.count();
		return count;
	}

	public void deleteEmployee() {
		employeeRepository.deleteAll();
		
	}

	

}
