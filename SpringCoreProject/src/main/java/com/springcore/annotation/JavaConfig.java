package com.springcore.annotation;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan(basePackages = "com.springcore.annotation")
public class JavaConfig {
	@Bean
	public Course getCourse()
	{
		Course course=new Course("Full Stack");
		return course;
	}
	
	@Bean
	public Student getStudent()
	{
		Student student=new Student(1, "Shubham", getCourse());
		return student;
	}

}
