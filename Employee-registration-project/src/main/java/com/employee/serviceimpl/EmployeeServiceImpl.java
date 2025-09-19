package com.employee.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.entity.Employee;
import com.employee.repo.EmployeeRepository;
import com.employee.service.EmployeeService;
import com.employee.utils.EmailUtils;

import jakarta.mail.MessagingException;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Autowired
	private EmailUtils emailUtils;
	
	@Override
	public boolean saveEmployee(Employee employee)  {
		Employee savedEmp = employeeRepository.save(employee);
		if(savedEmp.getEmpId()!=null)
		{
			String subject="Your Account is created at Shubham IT";
			String body="<h1 style=color:red>Congratulations and Welcome to you</h1>";
			try {
				emailUtils.sendMail(employee.getEmpEmail(), subject, body);
			} catch (MessagingException e) {
				e.printStackTrace();
			}
			return true;
		}
		return false;
	}

	@Override
	public Employee loginEmployee(String empEmail, Integer empPwd) {
		Employee employee = employeeRepository.findByEmpEmailAndEmpPwd(empEmail, empPwd);
		
		return employee;
	}

	@Override
	public List<Employee> getAllEmployee() {
		List<Employee> all = employeeRepository.findAll();
		return all;
	}

	@Override
	public Employee getEmpById(Integer empId) {
		return employeeRepository.findByEmpId(empId);
	}

	@Override
	public boolean updateEmployee(Employee employee) {
		Employee save = employeeRepository.save(employee);
		if(save!=null)
		{
			return true;
		}
		return false;
	}
	

}
