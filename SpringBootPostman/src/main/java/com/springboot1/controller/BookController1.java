package com.springboot1.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.springboot1.SpringBootPostmanApplication;
import com.springboot1.entities.Book;
import com.springboot1.services.BookService;

@RestController
public class BookController1 {

    private final SpringBootPostmanApplication springBootPostmanApplication;

    private final BookController bookController;

	@Autowired
	private BookService bookService;

    BookController1(BookController bookController, SpringBootPostmanApplication springBootPostmanApplication) {
        this.bookController = bookController;
        this.springBootPostmanApplication = springBootPostmanApplication;
    }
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
