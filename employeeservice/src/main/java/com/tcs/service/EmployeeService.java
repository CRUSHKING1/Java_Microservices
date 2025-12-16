package com.tcs.service;

import java.util.List;
import java.util.Map;

import com.tcs.entity.Employee;
import com.tcs.exception.EmployeeNotFoundException;
import com.tcs.exception.LaptopALreadyAssignedException;
import com.tcs.exception.LaptopNotFoundException;
import com.tcs.repository.EmployeeRepository;

public interface EmployeeService {
    
	Employee createEmployee(Employee emp);
	Employee addAsset(Integer  empid, Integer assetid ) throws EmployeeNotFoundException, LaptopNotFoundException, LaptopALreadyAssignedException;
	Employee getEmployeeById(Integer Id)throws EmployeeNotFoundException;
	List<Employee> getAllEmployee();
	Employee updateEmployeeDetails(Integer id, Employee emp ) throws EmployeeNotFoundException;
	String deleteEmployeeById(Integer id) throws EmployeeNotFoundException;
	
	
} 
