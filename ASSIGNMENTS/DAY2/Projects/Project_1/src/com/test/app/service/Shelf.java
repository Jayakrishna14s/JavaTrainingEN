package com.test.app.service;
import com.test.app.model.Book;

import java.util.*;


public class Shelf {
    public Shelf() {}

    public void arrange() {
        Book book1 = new Book(1, "Harry Potter", 700, "JK ROY");
        Book book2 = new Book(3, "Gullivers Travels", 500, "ANDREW");
        Book book3 = new Book(2, "Rip Wan Winkle", 600, "MAMATA BANARJEE");

        List<Book> books = new ArrayList<>();
        books.add(book1);
        books.add(book2);
        books.add(book3);
        

        Collections.sort(books);
        System.out.println(books);
    }
}