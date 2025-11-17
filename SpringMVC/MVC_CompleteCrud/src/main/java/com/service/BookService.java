package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.Book;
import com.repository.BookRepository;

@Service
public class BookService {
	//autowired repository
	@Autowired
	private BookRepository  bookRepository;
	
	public void addNewBook(Book book) {
		this.bookRepository.addNewBook(book);
	}
	
	public List<Book> getAllBooks() {
		List<Book> books = this.bookRepository.getAllBooks();
		return books;
	}
	
	public Book getSingleBookById( int id) {
		Book book = this.bookRepository.getSingleBookById(id);
		return book;
	}
	
	public void deleteBook( Book book) {
		this.bookRepository.deleteBookById(book);
	}
	
	public void updateData(Book book) {
		this.bookRepository.updateData(book);
	}
}
