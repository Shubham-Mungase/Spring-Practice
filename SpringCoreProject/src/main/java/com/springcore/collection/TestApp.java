package com.springcore.collection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestApp {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext(
				"com\\springcore\\collection\\collections.xml");
		Emp emp1=context.getBean("emp",Emp.class);
		System.out.println("Emp="+emp1);
	}

}
