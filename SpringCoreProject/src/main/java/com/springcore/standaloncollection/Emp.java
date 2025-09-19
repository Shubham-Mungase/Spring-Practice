package com.springcore.standaloncollection;

import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class Emp {
	private int empId;
	private String empName;
	private List<String> phones;
	private Set<String> address;
	private Map<String,String> courses;
	private Properties props;
	public Emp() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Emp(int empId, String empName, List<String> phones, Set<String> address, Map<String, String> courses,
			Properties props) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.phones = phones;
		this.address = address;
		this.courses = courses;
		this.props = props;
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
	public List<String> getPhones() {
		return phones;
	}
	public void setPhones(List<String> phones) {
		this.phones = phones;
	}
	
	public Set<String> getAddress() {
		return address;
	}
	public void setAddress(Set<String> address) {
		this.address = address;
	}
	public Map<String, String> getCourses() {
		return courses;
	}
	public void setCourses(Map<String, String> courses) {
		this.courses = courses;
	}
	public Properties getProps() {
		return props;
	}
	public void setProps(Properties props) {
		this.props = props;
	}
	@Override
	public String toString() {
		return "Emp [empId=" + empId + ", empName=" + empName + ", phones=" + phones + ", address=" + address
				+ ", courses=" + courses + ", props=" + props + "]";
	}

}
