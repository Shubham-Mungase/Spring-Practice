package dao;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;

import entites.StudentEntite;

public class StudentDaoImp implements StudentDao {
	JdbcTemplate jdbcTemplate;

	public JdbcTemplate getJdbcTemplate() {
		return jdbcTemplate;
	}

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public StudentDaoImp(JdbcTemplate jdbcTemplate) {
		super();
		this.jdbcTemplate = jdbcTemplate;
	}

	public StudentDaoImp() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public int insert(StudentEntite student) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int change(StudentEntite student) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int delete1(int stuid) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public StudentEntite getStudent(int stuid) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<StudentEntite> getStudents() {
		// TODO Auto-generated method stub
		return null;
	}
	
	

}
