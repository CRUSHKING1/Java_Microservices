package com.tcs.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tcs.client.LaptopClient;
import com.tcs.dto.LaptopResponseDTO;
import com.tcs.entity.Employee;
import com.tcs.exception.EmployeeNotFoundException;
import com.tcs.exception.LaptopALreadyAssignedException;
import com.tcs.exception.LaptopNotFoundException;
import com.tcs.repository.EmployeeRepository;

import feign.FeignException;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	
	 @Autowired
	 EmployeeRepository emprepo;
	 
	 @Autowired
	 LaptopClient lapclient;
	@Override
	public Employee createEmployee(Employee emp) {   
		return emprepo.save(emp);	 
	}

	public Employee addAsset(Integer employeeId, Integer assetId)
	        throws EmployeeNotFoundException, LaptopNotFoundException, LaptopALreadyAssignedException {
        
		LaptopResponseDTO lapdto;
	    try {
	        lapdto= lapclient.getLaptop(assetId);
	    } catch (FeignException.NotFound ex) {
	        throw new LaptopNotFoundException("Laptop Asset ID " + assetId + " not found");
	    }
        if(lapdto.getAssigned()==true) {
        	throw new LaptopALreadyAssignedException("Laptop already assigned");
        }
	    
	    
	    Employee emp = emprepo.findById(employeeId)
	            .orElseThrow(() -> new EmployeeNotFoundException("Employee Id Not Found"));

	   // Employee existingEmployee = emprepo.findByAssetId(assetId);

//	    if (existingEmployee != null && !existingEmployee.getAssetId().equals(emp.getAssetId())) {
//	        throw new LaptopALreadyAssignedException(
//	                "Asset ID " + assetId + " is already assigned to another employee");
//	    }
         if(emp.getAssetId()!=null) {
        	    throw new LaptopALreadyAssignedException(
             "Asset ID " + assetId + " is already assigned to another employee");
         }
	    emp.setAssetId(assetId);
	    return emprepo.save(emp);
	}



	@Override
	public Employee getEmployeeById(Integer Id) throws EmployeeNotFoundException {
		return emprepo.findById(Id).orElseThrow(()->new EmployeeNotFoundException());
	}

	@Override
	public List<Employee> getAllEmployee() {
		
		return emprepo.findAll();
	}

	@Override
	public Employee updateEmployeeDetails(Integer id, Employee emp) throws EmployeeNotFoundException {
		
		
		Employee emprecord= emprepo.findById(id).orElseThrow(()->new EmployeeNotFoundException("No employee found"));
		emprecord.setName(emp.getName());
		emprecord.setDept(emp.getDept());

		return emprepo.save(emprecord);
	}

	@Override
	public String deleteEmployeeById(Integer id) throws EmployeeNotFoundException {
	   if(!emprepo.existsById(id)) {
		   throw new EmployeeNotFoundException("No Employee Found");
	   }
		return "Delete successfull";
	}

}
