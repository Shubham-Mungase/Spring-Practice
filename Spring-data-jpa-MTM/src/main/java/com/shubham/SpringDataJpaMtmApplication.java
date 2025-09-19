package com.shubham;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.shubham.service.MovieService;

@SpringBootApplication
public class SpringDataJpaMtmApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext run = SpringApplication.run(SpringDataJpaMtmApplication.class, args);
		MovieService bean = run.getBean(MovieService.class);
		bean.insertMovie();
	}

}
