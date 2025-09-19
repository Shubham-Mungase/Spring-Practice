package com.springcore.lifecycle;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Emp1 implements InitializingBean,DisposableBean{

	private int empId;
	private String empName;
	
	public Emp1() {
		super();
		System.out.println("I am Emp1 Default Constructor");
	}

	public Emp1(int empId, String empName) {
		super();
		this.empId = empId;
		this.empName = empName;
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	@Override
	public void destroy() throws Exception {
		System.out.println("Destroy");
		
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		System.out.println("Init Set");
		
	}

	@Override
	public String toString() {
		return "Emp1 [empId=" + empId + ", empName=" + empName + "]";
	}
	

}
