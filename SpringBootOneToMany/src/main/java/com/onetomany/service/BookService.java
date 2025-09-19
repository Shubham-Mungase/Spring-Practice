package com.onetomany.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.onetomany.dao.BookRepository;
import com.onetomany.entity.Book;

@Component
public class BookService {
	@Autowired
	private BookRepository bookRepository;
	public List<Book> getAllBooks()
	{
		List<Book> booklist=(List<Book>)bookRepository.findAll();
		return booklist;
	}
	public Book getBookById(int bookid)
	{
		Book book=null;
		
		try {
			book=this.bookRepository.findByBookId(bookid);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return book;
	}
	public Book addBook(Book book)
	{
		Book res=null;
		try {
			res=this.bookRepository.save(book);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return res;
		
	}
	public void deleteBook(int bookid)
	{
		try {
			this.bookRepository.deleteById(bookid);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void updateBook(Book book,int bookid)
	{
		try {
			this.bookRepository.save(book);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

}
