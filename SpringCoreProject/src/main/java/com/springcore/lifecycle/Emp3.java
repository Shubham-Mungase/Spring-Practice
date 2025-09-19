package com.springcore.lifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class Emp3 {
	private int empId;
	private String empName;
	public Emp3() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Emp3(int empId, String empName) {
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
	public String toString() {
		return "Emp3 [empId=" + empId + ", empName=" + empName + "]";
	}
	@PostConstruct
	public void start()
	{
		System.out.println("Start");
	}
	@PreDestroy
	public void stop()
	{
		System.out.println("Stop");
	}

}
