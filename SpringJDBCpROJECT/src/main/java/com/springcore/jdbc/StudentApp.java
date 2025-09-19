package com.springcore.jdbc;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class StudentApp {
	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("com\\springcore\\jdbc\\config.xml");
		
		JdbcTemplate jdbcTemplate=context.getBean("jdbcTemplet",JdbcTemplate.class);
		String query="insert into student(id,sname,city) values(?,?,?)";
		int res=jdbcTemplate.update(query,1,"Shubham","Nagar");
		System.out.println("RECORD INSERTED="+res);
	}

}
