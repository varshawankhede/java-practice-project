package com.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Repository;

import com.entity.Book;

@Repository
public class BookRepository {
	
	//autowire hibernateTemplate-->getter and setter

	private HibernateTemplate hibernateTemplate;

	public HibernateTemplate getHibernateTemplate() {
		return hibernateTemplate;
	}

	public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
		this.hibernateTemplate = hibernateTemplate;
	}
	
	//-----------------------------save new book data------------------------------
	@Transactional
	public void addNewBook(Book book) {
		this.hibernateTemplate.save(book);
	}
	
	//---------------------get all book -------------------------------------------
	public List<Book> getAllBooks() {
		List<Book> books = this.hibernateTemplate.loadAll(Book.class);
		return books;
	}
	
	//-------------------get single book data------------------------------------------
	public Book getSingleBookById(int id) {
		Book book = this.hibernateTemplate.get(Book.class,id);
		return book;
	}
	
	//----------------------Delete single book-----------------------------------------
	@Transactional
	public void deleteBookById(Book book) {
		this.hibernateTemplate.delete(book);
	}
	
	//--------------------update book--------------------------------------------------
	@Transactional
	public void updateData(Book book) {
		this.hibernateTemplate.update(book);
	}
	
	
}
