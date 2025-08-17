package com.springboot_demo.vivek.controller;

import com.springboot_demo.vivek.model.Author;
import com.springboot_demo.vivek.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {
    // controller depends on service
    @Autowired
    private AuthorService authorService;

    // after dependency injection we need to make a constructor accepting the di object as para
    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping
    public List<Author> findAll() {
        return authorService.findAllAuthors();
    }

    @GetMapping("/{id}")
    public Author findById(@PathVariable Long id) {
        Author author = authorService.findAuthorById(id);
        if(author == null){
            return null;
        }
        else{
            return  author;
        }
    }

    // creating a new author
    @PostMapping
    public Author createAuthor(@RequestBody Author author) {
       return authorService.createAuthor(author);
    }
}
