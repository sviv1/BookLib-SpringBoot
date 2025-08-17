package com.springboot_demo.vivek.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public int id;
    public String name;
    public int popularity;

    @OneToMany(mappedBy = "author") // mappedBy tells that Book owns the foreign key
    // as author is the column name of book class or book entity
    private List<Book> books = new ArrayList<>();

    public Author() {
        // needed for jpa to create objects when fetching from db
    }
    public Author(String name,int popularity) {
        this.name=name;
        this.popularity=popularity;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPopularity() {
        return popularity;
    }

    public void setPopularity(int popularity) {
        this.popularity = popularity;
    }
}
