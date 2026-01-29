package com.thymeleaf_springboot.crudwebapp.service;

import com.thymeleaf_springboot.crudwebapp.model.Employee;

import java.util.List;

public interface EmployeeService {

List<Employee> getAllEmployees();
void saveEmployee(Employee employee);
Employee getEmployeeById(Long id);
void deleteEmployeeById(Long id);

}
