package com.springboot1.services;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;

import com.springboot1.entities.Book;

@Controller
public class BookService {
	private static List<Book> booklist=new ArrayList<Book>();
	static {
		booklist.add(new Book(1,"Book1","Author1"));
		booklist.add(new Book(2,"Book2","Author2"));
		booklist.add(new Book(3,"Book3","Author3"));
		booklist.add(new Book(4,"Book4","Author4"));
	}
	public List<Book> getAllBooks()
	{
		return booklist;
	}
	public Book getBookById(int bookid)
	{
		Book book=null;
		try
		{
			//book=booklist.stream().filter(b->b.getBookid()==bookid).findFirst().orElse(null);
			for(Book b:booklist)
			{
				if(b.getBookid()==bookid)
				{
					book=b;
				}
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return book;
	}
	public Book addBook(Book book)
	{
		booklist.add(book);
		return book;
	}
	public void deleteBook(int bookid)
	{
		booklist=booklist.stream().filter(b->b.getBookid()!=bookid).collect(Collectors.toList());
//		for(Book b:booklist)
//		{
//			if(b.getBookid()==bookid)
//				booklist.remove(b);
//		}
	}
	public void updateBook(Book book, int bookid)
	{
//		booklist=booklist.stream().map(b->{
//			if(b.getBookid()==bookid)
//			{
//				b.setAuthor(book.getAuthor());
//				b.setTitle(book.getTitle());
//			}
//			return b;
//		}).collect(Collectors.toList());
		
		int i=-1;
		for(Book b:booklist)
		{
			if(b.getBookid()==bookid)
				i=booklist.indexOf(b);
		}
		if(i!=-1)
		{
			booklist.set(i, book);
		}
	}
}
