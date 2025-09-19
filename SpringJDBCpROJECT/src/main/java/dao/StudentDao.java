package dao;

import java.util.List;

import entites.StudentEntite;

public interface StudentDao {
	public int insert(StudentEntite student);
	public int change(StudentEntite student );
	public int delete1(int stuid);
	public StudentEntite getStudent(int stuid);
	public List<StudentEntite> getStudents();
}
