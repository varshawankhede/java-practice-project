package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.entity.Book;
import com.service.BookService;

@Controller
public class BookController {
	// autowired service
	//handler methods
	@Autowired
	private BookService bookService;
	
	@RequestMapping(path="/")
	public String getIndexpage() {
		return "index";
	}
	@RequestMapping(path="addNewBook")
	public String addNewBook() {
		return"addNewBook";
	}
	 
	@RequestMapping(path="bookAddedSucess" , method=RequestMethod.POST)
	public String bookAddedSucess(@ModelAttribute Book book,Model model) {
		this.bookService.addNewBook(book);
		
		//get book data
		List<Book> books = this.bookService.getAllBooks();
		model.addAttribute("books",books);
		return "display";
		
	}
	@RequestMapping(path="/delete/{BookId}")
	public String deleteBookById(@PathVariable("BookId") int BookId,Model model) {
		//first get the delete
		Book book = this.bookService.getSingleBookById(BookId);
		//delete data
		this.bookService.deleteBook(book);
		
		//display data after deleting
		List<Book> books = this.bookService.getAllBooks();
		model.addAttribute("books",books);
		return "display";
		
	}
	@RequestMapping(path="/update/{BookId}")
	public String updateById(@PathVariable("BookId") int BookId , Model model) {
		//first we get the data which u want to update 
		Book book = this.bookService.getSingleBookById(BookId);
		
		//update the data
		model.addAttribute("books", book);
		return "update";
		
	}
	@RequestMapping(path="update/updateSucess")
	public String updateSucess(@ModelAttribute Book book,Model model) {
		this.bookService.updateData(book);
	   List<Book> books = (List<Book>)this.bookService.getAllBooks();
	   model.addAttribute("books", books);
		return"display";
	}
}
