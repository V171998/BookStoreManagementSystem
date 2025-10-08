package com.bookstore.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookstore.entity.MyBooks;
import com.bookstore.repository.MyBookRepository;

@Service
public class MyBookService {

	@Autowired
	private MyBookRepository mbr;

	public void save(MyBooks mybook) {

		mbr.save(mybook);

	}

	
	  public List<MyBooks> getAllBooks() { return mbr.findAll(); }
	  
	 
	  public void deleteById(int id)
	  {
		  mbr.deleteById(id);
	  }
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
}
