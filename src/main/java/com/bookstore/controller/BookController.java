package com.bookstore.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.bookstore.entity.Book;
import com.bookstore.entity.MyBooks;
import com.bookstore.service.BookServiceImpl;
import com.bookstore.service.MyBookService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class BookController {

	@Autowired
	private BookServiceImpl bs;
	
	@Autowired
	private MyBookService mbs ;
	
	@GetMapping("/")
	public String home()
	{
		return "home";
	}
	
	@GetMapping("/book_register")
	public String bookRegister(Model model)
	{
		model.addAttribute("book", new Book());
		return "bookRegister";
	}
	
	@GetMapping("/available_books")
	public ModelAndView getAllBooks()
	{
		List<Book> allBooks = bs.getAllBooks();
		
		
		return  new ModelAndView("bookList", "book", allBooks);
	}
	
	@PostMapping("/save")
	public String saveBooks(@Valid @ModelAttribute Book b , BindingResult br ,RedirectAttributes ra)
	{
		if (br.hasErrors()) {
			
			return "bookRegister";
		}
			bs.save(b);
			ra.addFlashAttribute("message", "Book Added SuccesFully");
		return"redirect:/available_books";
	}
	
	
	@GetMapping("/mybooklist")
	public String myBookList(Model model)
	{
		List<MyBooks> allBooks = mbs.getAllBooks();
		model.addAttribute("book" ,allBooks);
		
		return "myBookList";
		
	}
	
	
	@RequestMapping(("/mylist/{id}"))
	public String saveMyBookList(@PathVariable() int id )
	{
			Book b = bs.bookById(id);
			
		MyBooks myBooks = new MyBooks(b.getId(),b.getName(),b.getAuthor(),b.getPrice());
				
				mbs.save(myBooks);
		
				return"redirect:/mybooklist";
	}
	
	
	@RequestMapping("/editBook/{id}")
	public String editBook(@PathVariable() int id ,Model model)
	{
		Book byId = bs.bookById(id);
		model.addAttribute("book", byId);
		
		return "editBook";
	}
	
	
	@RequestMapping("/deleteBook/{id}")
	public String deleteBook(@PathVariable int id) {
		
		
		bs.deleteBookById(id);
		return "redirect:/available_books";
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
