package com.bookstore.service;

import java.util.List;

import com.bookstore.entity.Book;

public interface BookService {

	
	public void save(Book book);
	
	public void deleteBookById(int id);
	
	public List<Book> getAllBooks();
	
	public Book bookById( int id);
	
	
}
