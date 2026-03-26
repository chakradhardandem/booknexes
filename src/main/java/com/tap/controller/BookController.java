package com.tap.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tap.entity.Book;
import com.tap.service.BookService;

import jakarta.websocket.server.PathParam;

@RestController
public class BookController {
	
	@Autowired
	private BookService bookService;
	
	@GetMapping("/getBoook")
	public List<Book> getBooks() {
		return bookService.getBoook();
		
	}
	
	
	@GetMapping("/getBook/{id}")
	public Book getBook(@PathVariable("id") Integer bid) {
		return bookService.getBook(bid);
		
	}
	
	@PostMapping("/addBook")
	public Book addBook(@RequestBody Book book) {
		return bookService.addBook(book);
		
	}
	
	
	
	
	@PutMapping("/updateBook/{id}")
	public Book updateBook(@RequestBody Book book,@PathVariable("id") int bid) {
		return bookService.updateBook(book,bid);
		
	}
	
	@DeleteMapping("/deleteBook/{id}")
	public void deleteBook(@PathVariable("id") int bid) {
		bookService.deleteBook(bid);
		
	}
	
	
	
	
	

}
