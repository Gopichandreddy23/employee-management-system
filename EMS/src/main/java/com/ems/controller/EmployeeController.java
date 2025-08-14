package com.ems.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ems.dto.EmployeeDTO;
import com.ems.service.EmployeeService;

import lombok.AllArgsConstructor;
@CrossOrigin("*")
@RestController
@AllArgsConstructor
@RequestMapping("/api/employee")
public class EmployeeController {
	
	private EmployeeService employeeService;
	@PostMapping
	public ResponseEntity<EmployeeDTO> createEmployee(@RequestBody EmployeeDTO employeeDto){
		EmployeeDTO employee = employeeService.createEmployee(employeeDto);
		return new ResponseEntity<>(employee,HttpStatus.CREATED);
	}
	@GetMapping("/{id}")
	public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable("id") Long employeeId){
		EmployeeDTO employeeById = employeeService.getEmployeeById(employeeId);
		return ResponseEntity.ok(employeeById);
	}
	@GetMapping
	public ResponseEntity<List<EmployeeDTO>> getAllEmployees(){
		List<EmployeeDTO> allEmployee = employeeService.getAllEmployee();
		return ResponseEntity.ok(allEmployee);
		
	}
	@PutMapping("{id}")
	public ResponseEntity<EmployeeDTO> updateEmployee(@PathVariable("id") Long employeeId,@RequestBody EmployeeDTO updateEmployee){
		EmployeeDTO employeedto = employeeService.updateEmployee(employeeId, updateEmployee);
		return ResponseEntity.ok(employeedto);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteEmployee(@PathVariable("id") Long employeeId) {
	  employeeService.deleteEmployeeById(employeeId);
	    return ResponseEntity.ok("Employee deleted successfully");
	}

}
