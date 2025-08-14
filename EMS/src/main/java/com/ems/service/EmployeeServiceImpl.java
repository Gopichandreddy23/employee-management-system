package com.ems.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ems.dto.EmployeeDTO;
import com.ems.entity.Employee;
import com.ems.exception.ResourceNotFoundException;
import com.ems.mapper.EmployeeMapper;
import com.ems.repository.EmployeeRepository;

import lombok.AllArgsConstructor;
@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService{
    private EmployeeRepository employeeRepository;
	@Override
	public EmployeeDTO createEmployee(EmployeeDTO employeeDto) {
		Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
		Employee saveEmployee = employeeRepository.save(employee);
		return EmployeeMapper.mapToEmployeeDTO(saveEmployee);
	}
	@Override
	public EmployeeDTO getEmployeeById(Long employeeId) {
		// TODO Auto-generated method stub
		Employee employee = employeeRepository.findById(employeeId).orElseThrow(()->new ResourceNotFoundException("Employee is not exist with given id:"+employeeId));
		
		return EmployeeMapper.mapToEmployeeDTO(employee) ;
	}
	@Override
	public List<EmployeeDTO> getAllEmployee() {
		 List<Employee> employees = employeeRepository.findAll();
		    return employees.stream()
		            .map(employee -> EmployeeMapper.mapToEmployeeDTO(employee))
		            .collect(Collectors.toList());
	}
	@Override
	public EmployeeDTO updateEmployee(Long employeeId, EmployeeDTO updateEmployee) {
		Employee employee = employeeRepository.findById(employeeId).orElseThrow(()->new ResourceNotFoundException("Employee is not exist with given id:"+employeeId));
		employee.setFirstName(updateEmployee.getFirstName());
		employee.setLastName(updateEmployee.getLastName());
		employee.setEmail(updateEmployee.getEmail());
		Employee save = employeeRepository.save(employee);
		return EmployeeMapper.mapToEmployeeDTO(save);
	}
	@Override
	public void deleteEmployeeById(Long employeeId) {
		Employee employee = employeeRepository.findById(employeeId).orElseThrow(()->new ResourceNotFoundException("Employee is not exist with given id:"+employeeId));
		employeeRepository.deleteById(employeeId);
		
	}



}
