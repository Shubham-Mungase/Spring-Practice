package com.shubham;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.shubham.service.EmployeeService;

@SpringBootApplication
public class SpringDataJpaApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext applicationContext= SpringApplication.run(SpringDataJpaApplication.class, args);
	EmployeeService emp=applicationContext.getBean(EmployeeService.class);
	
	//emp.saveEmp();
	emp.saveEmps();
		
	}

}
