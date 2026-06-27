package com.bank.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.entity.Book;
import com.bank.repository.BookRepository;

@Service


public class BookServiceImp1 implements BookService{
	
	 @Autowired
	    private BookRepository repo;

	@Override
	public Book saveBook(Book book) {
		// TODO Auto-generated method stub
		return repo.save(book);
	}

	@Override
	public List<Book> getAllBooks() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public Book getBookById(Long id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}

	@Override
	public Book updateBook(Long id, Book book) {
		// TODO Auto-generated method stub
		Book b = repo.findById(id).orElse(null);

        if (b != null) {
            b.setTitle(book.getTitle());
            b.setAuthor(book.getAuthor());
            b.setPrice(book.getPrice());
            b.setQuantity(book.getQuantity());

            return repo.save(b);
        }
		return null;
	}

	@Override
	public void deleteBook(Long id) {
		// TODO Auto-generated method stub
		   repo.deleteById(id);
	}

}
