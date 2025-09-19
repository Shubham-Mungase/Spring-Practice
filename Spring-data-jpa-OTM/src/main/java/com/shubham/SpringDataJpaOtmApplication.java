package com.shubham;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.shubham.service.DepartmentService;

@SpringBootApplication
public class SpringDataJpaOtmApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(SpringDataJpaOtmApplication.class, args);
		DepartmentService bean = context.getBean(DepartmentService.class);
		
		bean.insertInfo();
	}

}
