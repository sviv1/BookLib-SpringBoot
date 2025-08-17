package com.springboot_demo.vivek.model;

import jakarta.persistence.*;

@Entity

public class Book {
    @Id // tells JPA this class should be mapped to a DB table
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto increment id
    private long id;
    private String title; // column in table

   @ManyToOne    // many books can be written by the same author
   @JoinColumn(name="author_id") // FK in book table
   private Author author; // coulmn in table

   public Book() {

   }
   public Book(String title, Author author) {
       this.title = title;
       this.author = author;
   }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    // When we run the app, Hibernate will automatically create a BOOK table in H2.
}
