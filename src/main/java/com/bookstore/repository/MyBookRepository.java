package com.bookstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookstore.entity.MyBooks;

public interface MyBookRepository extends JpaRepository<MyBooks, Integer>{

}
