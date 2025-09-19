package com.shubham.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shubham.entity.Department;

public interface DepartmentRepo extends JpaRepository<Department, Integer>{

}
