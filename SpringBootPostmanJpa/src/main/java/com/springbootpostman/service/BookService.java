package com.springbootpostman.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.springbootpostman.SpringBootPostmanJpaApplication;
import com.springbootpostman.dao.BookRepository;
import com.springbootpostman.entites.Book;

import jakarta.transaction.Transactional;

@Component
public class BookService {

    private final SpringBootPostmanJpaApplication springBootPostmanJpaApplication;
	@Autowired
	private BookRepository bookRepository;

    BookService(SpringBootPostmanJpaApplication springBootPostmanJpaApplication) {
        this.springBootPostmanJpaApplication = springBootPostmanJpaApplication;
    }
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
	@Transactional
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
