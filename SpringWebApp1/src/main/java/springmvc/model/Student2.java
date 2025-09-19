package springmvc.model;

import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

public class Student2 {

	private Long id;
	private String name;
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date date;
	private String gender;
	private List<String> courses;
	private String type;
	private Address address;
	public Student2() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Student2(Long id, String name, Date date, String gender, List<String> courses, String type,
			Address address) {
		super();
		this.id = id;
		this.name = name;
		this.date = date;
		this.gender = gender;
		this.courses = courses;
		this.type = type;
		this.address = address;
	}
	@Override
	public String toString() {
		return "Student2 [id=" + id + ", name=" + name + ", date=" + date + ", gender=" + gender + ", courses="
				+ courses + ", type=" + type + "]";
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public List<String> getCourses() {
		return courses;
	}
	public void setCourses(List<String> courses) {
		this.courses = courses;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	
}
