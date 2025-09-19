package com.employee.service;

import java.util.List;

import com.employee.entity.Employee;

public interface EmployeeService {
	
	public boolean saveEmployee(Employee employee);
	public Employee loginEmployee(String empEmail,Integer empPwd);
	public List<Employee> getAllEmployee();
	public Employee getEmpById(Integer empId);
	public boolean updateEmployee(Employee employee);
	
}
