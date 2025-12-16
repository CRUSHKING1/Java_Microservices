package com.tcs.controller;


import com.tcs.entity.Employee;
import com.tcs.exception.EmployeeNotFoundException;
import com.tcs.exception.LaptopALreadyAssignedException;
import com.tcs.exception.LaptopNotFoundException;
import com.tcs.service.EmployeeServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeServiceImpl employeeService;

    // Create Employee
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        Employee createdEmployee = employeeService.createEmployee(employee);
        return new ResponseEntity<>(createdEmployee, HttpStatus.CREATED);
    }

    // Get Employee by ID
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Integer id) throws EmployeeNotFoundException {
        Employee employee = employeeService.getEmployeeById(id);
        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

    // Get All Employees
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployee();
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    // Update Employee details
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployeeDetails(@PathVariable Integer id, @RequestBody Employee employee)
            throws EmployeeNotFoundException {
        Employee updatedEmployee = employeeService.updateEmployeeDetails(id, employee);
        return new ResponseEntity<>(updatedEmployee, HttpStatus.OK);
    }

    // Delete Employee by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployeeById(@PathVariable Integer id) throws EmployeeNotFoundException {
        String message = employeeService.deleteEmployeeById(id);
        return new ResponseEntity<>(message, HttpStatus.OK);
    }

    // Add Laptop Asset to Employee
    @PostMapping("/{id}/assign-asset/{assetId}")
    public ResponseEntity<Employee> addAssetToEmployee(@PathVariable Integer id,@PathVariable Integer assetId)
            throws EmployeeNotFoundException, LaptopNotFoundException, LaptopALreadyAssignedException {
        Employee updatedEmployee = employeeService.addAsset(id, assetId);
        return new ResponseEntity<>(updatedEmployee, HttpStatus.OK);
    }

}
