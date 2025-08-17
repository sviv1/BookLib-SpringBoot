package com.springboot_demo.vivek.controller;

import com.springboot_demo.vivek.model.Book;
import com.springboot_demo.vivek.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
  private final BookService bookService;
  public BookController(BookService bookService) {
    this.bookService = bookService;
  }

  @GetMapping
  public List<Book> getAllBooks(){
      return bookService.getAllBooks();
  }

  @GetMapping("/{id}")
  public ResponseEntity<Book> getBookById(@PathVariable long id) {
      Book book = BookService.getBookById(id);
      if (book != null) {
          return ResponseEntity.ok(book);
      } else {
          return ResponseEntity.notFound().build();
      }
  }

  @GetMapping("/by-author/{authorId}")
  public ResponseEntity<List<Book>> getBooksByAuthorId(@PathVariable Long authorId) {

      List<Book> booksByAuthorID = bookService.getAllBooksByAuthorId(authorId);
      return ResponseEntity.ok(booksByAuthorID);

  }

    // Add a new book
    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book,@RequestParam Long authorId) {
      Book savedBook =bookService.addBook(book,authorId);
      return ResponseEntity.ok(savedBook);
    }

    // Delete a book
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBookById(id);
        return ResponseEntity.noContent().build();
    }
}
