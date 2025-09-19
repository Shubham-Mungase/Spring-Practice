package com.employee.controller;
import com.employee.serviceimpl.EmployeeServiceImpl;

import jakarta.websocket.server.PathParam;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import com.employee.entity.Employee;
import com.employee.service.EmployeeService;

@Controller
public class EmployeeController {

    private final EmployeeServiceImpl employeeServiceImpl;
	
	@Autowired
	private EmployeeService employeeService;


    EmployeeController(EmployeeServiceImpl employeeServiceImpl) {
        this.employeeServiceImpl = employeeServiceImpl;
    }
	
	
	
	@GetMapping("/register")
	public String empRegister(Model model)
	{
		model.addAttribute("empObj", new Employee());
		return "registerViwe";
	}
	@PostMapping("/register")
	public String saveEmp(Employee employee,Model model)
	{
		boolean status = employeeService.saveEmployee(employee);
		if(status)
		{
			model.addAttribute("msg", "Registration successfull");
		}
		else
		{
			model.addAttribute("msg1","Registration Failed...");
			
		}
		model.addAttribute("empObj", new Employee());
		return "registerViwe";
		
	}
	@GetMapping("/login")
	public String empLogin(Model model)
	{
		model.addAttribute("empObj", new Employee());
		return "index";
	}
	@PostMapping("/login")
	public String loginHandle(Employee employee,Model model)
	{
		Employee loginEmployee = employeeService.loginEmployee(employee.getEmpEmail(), employee.getEmpPwd());
		if(loginEmployee!=null)
		{
			model.addAttribute("msg",loginEmployee.getEmpName()+" Welcome to shubham IT");
			model.addAttribute("loginEmployee",loginEmployee);
			return "dashbord";
		}
			
		else
		{
			model.addAttribute("msg", "Invalid credintials");
			return "index";
			
		}
			
	}
	@GetMapping("/allemps")
	public String getAllEmps(Model model)
	{
		List<Employee> allEmployee = employeeServiceImpl.getAllEmployee();
		model.addAttribute("emps", allEmployee);
		return "to-do";
	}
	
	@GetMapping("/edit/{empId}")
	public String editEmp(@PathVariable("empId") Integer id ,Model model)
	{
		System.out.println("Id===="+id);
		Employee empById = employeeService.getEmpById(id);
		System.out.println(empById.getEmpDob());
		model.addAttribute("emp1", empById);
		return "update";
	}
	@PostMapping("/updateemp")
	public String updateEmp(Employee employee,Model model)
	{
		boolean updateEmployee = employeeService.updateEmployee(employee);
		if(updateEmployee)
		{
			model.addAttribute("msg","Employee is updated");
			return "allemps";
		}
		else
		{
			model.addAttribute("msg","Employee is NOT updated");
			return "edit";
		}
		
	}
	
	
	@GetMapping("/logout")
	public String logout()
	{
		return "index";
	}

}
