package com.springboot_demo.vivek.service;

import com.springboot_demo.vivek.NotificationRequestDTO;
import com.springboot_demo.vivek.model.Author;
import com.springboot_demo.vivek.model.Book;
import com.springboot_demo.vivek.repository.AuthorRepository;
import com.springboot_demo.vivek.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class BookService {
    @Autowired // dependency injection
    private static BookRepository bookRepository;
    @Autowired
    private static AuthorRepository authorRepository;

    @Autowired
    private static RestClient notificationClient;

    public BookService(BookRepository bookRepository,AuthorRepository authorRepository,RestClient notificationClient) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.notificationClient = notificationClient;
    }
    public List<Book> getAllBooks(){
       return bookRepository.findAll();
    }
    public static Book getBookById(long id) {
        return bookRepository.findById(id).get();
    }
    public Book addBook(Book book,Long  author_id) {

        // we will search for the authorId in Author class that if it exists or not
        Author author = authorRepository.findById(author_id).get();
        if(author==null){
            throw new RuntimeException("Author Not Found");
        }
        else{
            book.setAuthor(author);
        }

        Book savedBook = bookRepository.save(book);

        // after saving the book call the restClient to call notificationService
    try {
        notificationClient.post()
                .uri("/api/notifications")
                .body(new NotificationRequestDTO("Book created: " + savedBook.getTitle() + "(Author: " + author.getName() + ")"))
                .retrieve()
                .toBodilessEntity();
    }catch (Exception e){
        e.printStackTrace();
    }

        return savedBook;
    }

    public List<Book> getAllBooksByAuthorId(Long authorId) {
        return bookRepository.findByAuthorId(authorId);
    }

    public void deleteBookById(long id) {
        bookRepository.deleteById(id);
    }


}
