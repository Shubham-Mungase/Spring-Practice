package com.springcore.annotation;

import org.springframework.stereotype.Component;

public class Student {
	private int rollno;
	private String name;
	private Course course;
	public Student(int rollno, String name, Course course) {
		super();
		this.rollno = rollno;
		this.name = name;
		this.course = course;
	}
	public int getRollno() {
		return rollno;
	}
	public void setRollno(int rollno) {
		this.rollno = rollno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Course getCourse() {
		return course;
	}
	public void setCourse(Course course) {
		this.course = course;
	}
	@Override
	public String toString() {
		return "Student [rollno=" + rollno + ", name=" + name + ", course=" + course + "]";
	}
	
	

}
