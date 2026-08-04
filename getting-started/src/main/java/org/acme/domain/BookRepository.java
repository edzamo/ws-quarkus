package org.acme.domain;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class BookRepository {


    public List<Book> getBooksFromDatabase() {
        // Simulate fetching books from a database
        List<Book> books = new ArrayList<>();
        books.add(new Book(1,"The Great Gatsby", "F. Scott Fitzgerald", 2020));
        books.add(new Book(2,"To Kill a Mockingbird", "Harper Lee", 2019));
        return books;
    }
    
}
