package com.ems.service;

import java.util.List;

import com.ems.dto.EmployeeDTO;
public interface EmployeeService {
	EmployeeDTO createEmployee(EmployeeDTO employeeDto);
	EmployeeDTO getEmployeeById(Long employeeId);
//	List<EmployeeDTO> getAllEmployees();
	List<EmployeeDTO> getAllEmployee();
	EmployeeDTO updateEmployee(Long employeeId,EmployeeDTO updateEmployee);
	void deleteEmployeeById(Long employeeId);

}
