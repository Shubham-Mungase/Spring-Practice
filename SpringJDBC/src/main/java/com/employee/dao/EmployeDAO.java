package com.employee.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.employee.model.Employee;

@Component
public class EmployeDAO {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	public int save(Employee employee)
	{
		String query="insert into employee(eid,name,salary) values(?,?,?)";
		int res = jdbcTemplate.update(query, employee.getEid(),employee.getName(),employee.getSalary());
		return res;
	}
	public void updateSalary(Double newsal,Integer id)
	{
		String query="update employee set salary=? where eid=?";
		int update = jdbcTemplate.update(query,newsal,id);
		if(update==1)
		{
			System.out.println("Updated");
		}
	}
	public void deleteEmployee(Integer id)
	{
		String query="delete from employee where eid=?";
		int update = jdbcTemplate.update(query,id);
		if(update==1)
		{
			System.out.println("Deleted");
		}
	}
	
	public void getAllEmployee()
	{
		String query="Select * from employee";
		
		List<Employee> list = jdbcTemplate.query(query,new  BeanPropertyRowMapper<Employee>(Employee.class));
		
		for(Employee e:list)
		{
			System.out.println(e.toString());
		}
	}

}
