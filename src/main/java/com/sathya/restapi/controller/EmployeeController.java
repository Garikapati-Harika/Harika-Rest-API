package com.sathya.restapi.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.restapi.models.Employee;
import com.sathya.restapi.service.EmployeeService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/v1/employees")

public class EmployeeController {
	@Autowired
	EmployeeService employeeService;
	@GetMapping("/greet")
	public String greeting()
	{ 
		return "Hi Frnds Welcome to RestAPI classes...";
	}
	@PostMapping("/save")
	public ResponseEntity<Employee> saveEmployee(@RequestBody @Valid Employee employee) {
		Employee savedEmployee=employeeService.SaveEmployeeData(employee);
		return ResponseEntity.status(HttpStatus.CREATED)
				             .header("info","Data Saved Successfully")
				             .body(savedEmployee);
	
		
	}
	@GetMapping("/getAll")
		public ResponseEntity<List<Employee>> getEmployee()
		{
		  List<Employee> employees=employeeService.getallEmp();
		  return ResponseEntity.status(HttpStatus.OK)
				               .header("info","Data Retrieved Succesfully")
				               .body(employees);
		}
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getEmployeeId(@PathVariable("id") Long id)
	{
		Employee employee= employeeService.getEmp(id);
		return ResponseEntity.ok(employee);
		
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Object> deleteById(@PathVariable("id") Long id)
	{
		employeeService.DeleteEmp(id);
		return ResponseEntity.noContent().build();
	}
	
	
	@PutMapping("/{id}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable("id") Long id,@RequestBody Employee updateEmployeeDetails)
	{

		Employee employee= employeeService.updateEmployee(id, updateEmployeeDetails);
		return ResponseEntity.status(HttpStatus.OK)
				             .header("info", "dta not found")
				             .body(employee);
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<Employee> specficEmp(@PathVariable("id") Long id,@RequestBody Map<String,Object> updateEmployeeDetails)
	{

		Employee employee= employeeService.updateSpecificEmployee(id, updateEmployeeDetails);
		return ResponseEntity.status(HttpStatus.OK)
				             .header("info", "dta not found")
				             .body(employee);
	}
	
	@PostMapping("/bulk")
	public ResponseEntity<List<Employee>> saveAllEmployee(@RequestBody List<Employee> empData)
	{
		 List<Employee> employees=employeeService.saveEmp(empData);
		 return ResponseEntity.status(HttpStatus.CREATED)
				              .header("info","Data Saved Successfully")
				              .body(employees);
	}           
	
	@GetMapping("/count")
	public ResponseEntity<Long> EmployeeCount()
	{
		Long count=employeeService.empCount();
		return ResponseEntity.status(HttpStatus.OK)
		                     .header("info","Got the data")
		                     .body(count);
	}

	@DeleteMapping("/deleteAll")
	public ResponseEntity<Void> deleteEmp()
	{
	    employeeService.deleteEmployee();
		return ResponseEntity.noContent().build();
	}
	
}
