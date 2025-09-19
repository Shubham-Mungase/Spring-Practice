package com.springcore.ref;

public class Emp {
	private int empId;
	private String empName;
	private float salary;
	private Dept deptObj;
	public Emp() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Emp(int empId, String empName, float salary, Dept deptObj) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.salary = salary;
		this.deptObj = deptObj;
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
	public float getSalary() {
		return salary;
	}
	public void setSalary(float salary) {
		this.salary = salary;
	}
	public Dept getDeptObj() {
		return deptObj;
	}
	public void setDeptObj(Dept deptObj) {
		this.deptObj = deptObj;
	}
	@Override
	public String toString() {
		return "Emp [empId=" + empId + ", empName=" + empName + ", salary=" + salary + ", deptObj=" + deptObj + "]";
	}
	
	

}
