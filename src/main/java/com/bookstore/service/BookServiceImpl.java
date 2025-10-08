package com.bookstore.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookstore.entity.Book;
import com.bookstore.repository.BookRepository;

@Service
public class BookServiceImpl implements BookService {

	@Autowired
	private BookRepository br;
	
	@Override
	public void save(Book book) {
		
		  br.save(book);
		
	}

	@Override
	public List<Book> getAllBooks() {
		
		List<Book> list = br.findAll();
		return list;
	}

	@Override
	public Book bookById(int id) {
		
		Book book = br.findById(id).get();
		return book;
	}

	@Override
	public void deleteBookById(int id) {
		
		br.deleteById(id);
		
	}

}
