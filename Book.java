package com.examly.model;

public class Book {

    private String libraryName;
    private int totalBooks;
    private String author;

    public Book(String libraryName, int totalBooks, String author) {
        this.libraryName = libraryName;
        this.totalBooks = totalBooks;
        this.author = author;
    }

    public void checkBookStock() {
        if (totalBooks < 10) {
            System.out.println("The stock is low.");
        } else {
            System.out.println("Sufficient books available in the library.");
        }
    }
}