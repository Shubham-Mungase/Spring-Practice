package com.onetoone.dao;

import org.springframework.data.repository.CrudRepository;

import com.onetoone.entity.Book;

public interface BookRepository extends CrudRepository<Book, Integer>{
	public Book findByBookId(int id);
	

}
