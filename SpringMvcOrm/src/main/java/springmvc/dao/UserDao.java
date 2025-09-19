package springmvc.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import springmvc.model.User;
@Repository
public class UserDao {
	@Autowired
	HibernateTemplate hibernateTemplate;

	public UserDao() {
		super();
		// TODO Auto-generated constructor stub
	}

	public UserDao(HibernateTemplate hibernateTemplate) {
		super();
		this.hibernateTemplate = hibernateTemplate;
	}

	public HibernateTemplate getHibernateTemplate() {
		return hibernateTemplate;
	}

	public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
		this.hibernateTemplate = hibernateTemplate;
	}
	//@org.springframework.transaction.annotation.Transactional(readOnly = false) 
	@Transactional(readOnly = false)
	public int saveUser(User user)
	{
		int id=(Integer)hibernateTemplate.save(user);
		return id;
	}
	

}
