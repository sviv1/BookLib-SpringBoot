package com.springboot_demo.vivek.repository;

import com.springboot_demo.vivek.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;

import java.util.List;


public interface BookRepository extends JpaRepository<Book,Long> {
    List<Book> findByAuthorId(Long authorId);  // auto create sql query for this method signature
}
