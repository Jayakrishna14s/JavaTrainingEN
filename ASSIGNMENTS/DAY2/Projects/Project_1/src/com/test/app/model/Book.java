package com.test.app.model;


public class Book implements Comparable<Book> {
    private int id;
    private String name;
    private int pages;
    private String author;

    public Book() {}

    public Book(int id, String name, int pages, String author) {
        this.id = id;
        this.name = name;
        this.pages = pages;
        this.author = author;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    } 

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPages() {
        return this.pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public String getAuthor() {
        return this.author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public String toString() {
        return "[id: " + this.id + ", name: " + this.name + ", pages: " + this.pages + ", author: " + this.author + "]"; 
    }

    @Override
    public int compareTo(Book o) {
        return this.id - o.id;
    }
}