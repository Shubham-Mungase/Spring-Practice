package com.shubham.service;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.shubham.entity.Department;
import com.shubham.entity.Teacher;
import com.shubham.repo.DepartmentRepo;

@Service
public class DepartmentService {
	
	private DepartmentRepo departmentRepo;

	public DepartmentService(DepartmentRepo departmentRepo) {
		super();
		this.departmentRepo = departmentRepo;
	}
	
	public void insertInfo()
	{
		Department department=new Department();
		department.setDeptName("Computer");
		department.setHodName("s.m. Shirke");
		
		Teacher teacher1=new Teacher();
		teacher1.setTeacherName("d.m. Nimase");
		teacher1.setTeacherSalary(80000.0);
		teacher1.setDob(LocalDate.now());
		
		Teacher teacher2=new Teacher();
		teacher2.setTeacherName("m.s. Dhode");
		teacher2.setTeacherSalary(90000.0);
		teacher2.setDob(LocalDate.now().plusYears(2));
		
		List<Teacher> asList = Arrays.asList(teacher1,teacher2);
		
		department.setTeacher(asList);
		teacher1.setDepartment(department);
		teacher2.setDepartment(department);
		
		departmentRepo.save(department);
		
		System.out.println("Record save...");
		
		
		
		
		
	}

}
