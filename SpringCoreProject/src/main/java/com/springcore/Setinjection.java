package com.springcore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Setinjection {
	public static void main(String[] args) {
		 System.out.println( "Hello World!" );
	        ApplicationContext context=new ClassPathXmlApplicationContext("com\\springcore\\config_P.xml");
	        Student student1=(Student)context.getBean("student1");
	        System.out.println(student1);
	        Student student2=(Student)context.getBean("student2");
	        System.out.println(student2);
	}

}
