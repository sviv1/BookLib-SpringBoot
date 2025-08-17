package com.springboot_demo.vivek.service;

import com.springboot_demo.vivek.NotificationRequestDTO;
import com.springboot_demo.vivek.model.Author;
import com.springboot_demo.vivek.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class AuthorService {
    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private RestClient notificationClient;

    // we need to initiate the authorService to use further and we will need the repo obj to access operations


    public AuthorService(AuthorRepository authorRepository,RestClient notificationClient) {
        this.authorRepository = authorRepository;
        this.notificationClient = notificationClient;
    }

    public Author createAuthor(Author author) {
        Author savedAuthor = authorRepository.save(author);

        try {
            notificationClient.post()
                    .uri("/api/notifications")
                    .body(new NotificationRequestDTO("Author :" + savedAuthor.getName() + "is Registered"))
                    .retrieve()
                    .toBodilessEntity();
        } catch (Exception e) {
            throw e;
        }

        return savedAuthor;
    }

    public List<Author> findAllAuthors() {
        return authorRepository.findAll();
    }

    public Author findAuthorById(Long id) {
        return authorRepository.findById(id).get();
    }

}
