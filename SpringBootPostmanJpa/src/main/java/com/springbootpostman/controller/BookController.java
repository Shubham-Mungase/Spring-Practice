package com.springbootpostman.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.springbootpostman.entites.Book;
import com.springbootpostman.service.BookService;

@RestController
public class BookController {
	@Autowired
	private BookService bookService;
	@GetMapping("/books1")
	public ResponseEntity<List<Book>> getBooks1()
	{
		List<Book> booklist=this.bookService.getAllBooks();
		if(booklist.size()<=0)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.of(Optional.of(booklist));
	}
	@GetMapping("books1/{bookid}")
	public ResponseEntity<Book> getBookById1(@PathVariable("bookid") int bookid)
	{
		Book book=this.bookService.getBookById(bookid);
		if(book==null)
		{
			System.out.println("In Controller DEBUH: Book with Id "+bookid+"not found");
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
			
		}
		return ResponseEntity.of(Optional.of(book));
	}
	@PostMapping("/books1/{bookid}")
	public ResponseEntity<Book> addBook1(@RequestBody Book book)
	{
		Book b=null;
		try {
			b=this.bookService.addBook(book);
			return ResponseEntity.of(Optional.of(b));
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
	@DeleteMapping("books1/{bookid}")
	public ResponseEntity<Void> deleteBook1(@PathVariable("bookid") int bookid)
	{
		try {
			this.bookService.deleteBook(bookid);
			return ResponseEntity.ok().build();
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
	@PutMapping("books1/{bookid}")
	public ResponseEntity<Book> updateBook1(@RequestBody Book book,@PathVariable("bookid") int bookid)
	{
		try {
			this.bookService.updateBook(book, bookid);
			return ResponseEntity.ok().body(book);
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

}
