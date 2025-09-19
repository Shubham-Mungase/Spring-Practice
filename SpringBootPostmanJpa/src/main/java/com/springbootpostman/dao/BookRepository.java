package com.springbootpostman.dao;

import org.springframework.data.repository.CrudRepository;

import com.springbootpostman.entites.Book;

public interface BookRepository extends CrudRepository<Book, Integer>{
	public Book findByBookId(int id);

}
