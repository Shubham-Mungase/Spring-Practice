package com.springcore.constructor;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com\\springcore\\constructor\\config.xml");
		Addition add1=context.getBean("add1",Addition.class);
		System.out.println("add1="+add1);
		Addition add2=context.getBean("add2",Addition.class);
		System.out.println("add2="+add2);
		Addition add3=context.getBean("add3",Addition.class);
		System.out.println("add3="+add3);
		
	}

}
