package com.bookstore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.bookstore.service.MyBookService;


@Controller
public class MyBookController {

	
	@Autowired
	private MyBookService mbs;
	
	@RequestMapping("/delete/{id}")
	public String deleteBook(@PathVariable() int id) {
			
		mbs.deleteById(id);
		
		return "redirect:/mybooklist";
	}
	
	
	
	
	
}
