package com.shubham.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.shubham.SpringDataJpaApplication;
import com.shubham.entity.Employee;
import com.shubham.repo.EmployeeRepo;

@Service
public class EmployeeService {

	private final SpringDataJpaApplication springDataJpaApplication;

	private EmployeeRepo employeeRepo;

	public EmployeeService(EmployeeRepo employeeRepo, SpringDataJpaApplication springDataJpaApplication) {
		super();
		this.employeeRepo = employeeRepo;
		this.springDataJpaApplication = springDataJpaApplication;
	}

	public void saveEmp() {
		Employee employee = new Employee();
		employee.setEmpId(101);
		employee.setEmpName("Shubham");
		employee.setSalary(200000.00);

		employeeRepo.save(employee);

		System.out.println("Record save....");
	}

	public void saveEmps() {
		Employee e1 = new Employee(102, "Suhani", 30000.0);
		Employee e2 = new Employee(103, "Mahesh", 40000.0);
		Employee e3 = new Employee(104, "Vaishnavi", 60000.0);

		List<Employee> emp = Arrays.asList(e1, e2, e3);

		employeeRepo.saveAll(emp);

		System.out.println("Records are saved...");

	}

	public void getEmp(Integer id) {
		employeeRepo.findById(id);	
	}
}
