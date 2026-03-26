package com.tap.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tap.entity.Book;
import com.tap.repository.BookRepository;


@Service
public class BookService {
	
	@Autowired
	private BookRepository bookRepository;

	public List<Book> getBoook() {
		List<Book> books=(List<Book>) bookRepository.findAll();
		return books;
		
	}

	

	public Book getBook(int bid) {
		Book book=bookRepository.getBookById(bid);
		return book;
	}



	


	public Book addBook(Book book) {
		Book b=bookRepository.save(book);
		return b;
	}



	



	public Book updateBook(Book book, int bid) {
		if(bookRepository.findById(bid)!=null) {
			return bookRepository.save(book);
			
		}
		else {
			return null;
		}
		
		
	}



	public void deleteBook(int bid) {
		
		bookRepository.deleteById(bid);
		
	}
	
	
	

}
