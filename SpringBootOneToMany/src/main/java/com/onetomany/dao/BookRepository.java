package com.onetomany.dao;

import org.springframework.data.repository.CrudRepository;

import com.onetomany.entity.Book;

public interface BookRepository extends CrudRepository<Book, Integer>{
	public Book findByBookId(int bookId);
}
