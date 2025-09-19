package com.springcore.lifecycle;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestClass {
	public static void main(String[] args) {
		AbstractApplicationContext context = new ClassPathXmlApplicationContext(
				"com\\springcore\\lifecycle\\lifeconfig.xml");
//		Emp emp1=(Emp)context.getBean("emp");
//		
//		System.out.println(emp1);
//		context.registerShutdownHook();
		
//		Emp1 emp2 = (Emp1) context.getBean("emp1");
//		System.out.println(emp2);
//		context.registerShutdownHook();
		
		Emp3 emp3= (Emp3) context.getBean("emp3");
		System.out.println(emp3);
		context.registerShutdownHook();

	}

}
