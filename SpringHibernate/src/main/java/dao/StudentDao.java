package dao;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.orm.hibernate5.HibernateTemplate;

import entity.Student;


public class StudentDao {
	private HibernateTemplate hibernateTemplate;

	public HibernateTemplate getHibernateTemplate() {
		return hibernateTemplate;
	}

	public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
		this.hibernateTemplate = hibernateTemplate;
	}

	public StudentDao() {
		super();
		// TODO Auto-generated constructor stub
	}

	public StudentDao(HibernateTemplate hibernateTemplate) {
		super();
		this.hibernateTemplate = hibernateTemplate;
	}
	@Transactional
	public int insert(Student stu)
	{
		Integer res;
		res=(Integer)this.hibernateTemplate.save(stu);
		return res;
	}
	@Transactional
	public Student getStudent(int studentId)
	{
		Student student =hibernateTemplate.get(Student.class, studentId);
		return student;
	}
	@Transactional
	public List<Student> getStudents()
	{
		return hibernateTemplate.loadAll(Student.class);
	}
	@Transactional
	public void deleteStudent(int studentId)
	{
		Student student =hibernateTemplate.get(Student.class, studentId);
		this.hibernateTemplate.delete(student);
	}
	@Transactional
	public void updateStudent(Student stu)
	{
		this.hibernateTemplate.update(stu);
	}
	
	
	

}
