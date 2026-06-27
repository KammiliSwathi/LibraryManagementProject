package com.bank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.entity.Book;
import com.bank.service.BookService;

@RestController
@RequestMapping("/books")
public class BookController {
	
	 @Autowired
	    private BookService service;

	    @PostMapping
	    public Book addBook(@RequestBody Book book) {
	        return service.saveBook(book);
	    }

	    @GetMapping
	    public List<Book> getAllBooks() {
	        return service.getAllBooks();
	    }

	    @GetMapping("/{id}")
	    public Book getBook(@PathVariable Long id) {
	        return service.getBookById(id);
	    }

	    @PutMapping("/{id}")
	    public Book updateBook(@PathVariable Long id,
	                           @RequestBody Book book) {
	        return service.updateBook(id, book);
	    }

	    @DeleteMapping("/{id}")
	    public String deleteBook(@PathVariable Long id) {
	        service.deleteBook(id);
	        return "Book Deleted Successfully";
	    }

}
