package com.employee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.employee.dao.EmployeDAO;
import com.employee.model.Employee;

@SpringBootApplication
public class SpringJdbcApplication {

    private final EmployeDAO employeDAO;

    SpringJdbcApplication(EmployeDAO employeDAO) {
        this.employeDAO = employeDAO;
    }

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringJdbcApplication.class, args);
		EmployeDAO dao = context.getBean(EmployeDAO.class);
		Employee employee =new Employee();
		employee.setEid(4);
		employee.setName("Dadasaheb");
		employee.setSalary(600000.00);
		int save = dao.save(employee);
		if(save==1)
		{
			System.out.println("Record inserted");
		}
		else
		{
			System.out.println("Failed");
		}
		
		//dao.updateSalary(300000.00, 2);
		//dao.deleteEmployee(1);
		
		dao.getAllEmployee();
		
	}

}
