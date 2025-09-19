package com.steno;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.steno.service.CitizenService;
import com.steno.service.UserService;

@SpringBootApplication
public class SpringDataJpaOtoApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext run = SpringApplication.run(SpringDataJpaOtoApplication.class, args);
		
//		CitizenService bean = run.getBean(CitizenService.class);
//		bean.insertCitizen();
		
		UserService userService = run.getBean(UserService.class);
		
		userService.insertUser();
	}

}
