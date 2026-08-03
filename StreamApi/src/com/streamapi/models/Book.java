package com.streamapi.models;

public class Book {
    public String title, author, genre;
    public int year;

    public Book(String title, String author, int year, String genre) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.genre = genre;
    }
}
