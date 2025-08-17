package com.springboot_demo.vivek.repository;

import com.springboot_demo.vivek.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author,Long> {
}
