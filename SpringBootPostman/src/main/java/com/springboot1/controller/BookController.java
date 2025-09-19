package com.springboot1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.springboot1.entities.Book;
import com.springboot1.services.BookService;
@RestController
public class BookController {

	@Autowired
	private BookService bookService;
	@GetMapping("/books")
	public List<Book> getBooks()
	{
		return this.bookService.getAllBooks();
	}
	@GetMapping("/books/{bookid}")
	public Book getBookByid(@PathVariable ("bookid") int bookid )
	{
		return this.bookService.getBookById(bookid);
	}
	@PostMapping("/books")
	public Book addBook(@RequestBody Book book)
	{
		Book b=this.bookService.addBook(book);
		return b;
	}
	@DeleteMapping("/books/{bookid}")
	public void deleteBook(@PathVariable ("bookid") int bookid)
	{
		this.bookService.deleteBook(bookid);
	}
	@PutMapping("/books/{bookid}")
	public Book updateBook(@RequestBody Book book,@PathVariable("bookid") int bookid)
	{
		this.bookService.updateBook(book, bookid);
		return book;
	}
}
