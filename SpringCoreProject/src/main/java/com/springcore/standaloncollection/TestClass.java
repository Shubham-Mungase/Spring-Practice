package com.springcore.standaloncollection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class TestClass {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext(
				"com/springcore/standaloncollection/collections.xml");
		Emp emp1=context.getBean("emp",Emp.class);
		System.out.println("Emp="+emp1);
	}
}
