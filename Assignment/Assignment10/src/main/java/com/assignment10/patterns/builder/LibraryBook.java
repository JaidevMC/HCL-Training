package com.assignment10.patterns.builder;

public class LibraryBook {

    private final String title;
    private final String author;
    private final String isbn;
    private final String category;

    private LibraryBook(Builder builder) {
        this.title = builder.title;
        this.author = builder.author;
        this.isbn = builder.isbn;
        this.category = builder.category;
    }

    public void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
        System.out.println("Category: " + category);
    }

    public static class Builder {

        private final String title;
        private final String author;
        private String isbn;
        private String category;

        public Builder(String title, String author) {
            this.title = title;
            this.author = author;
        }

        public Builder isbn(String isbn) {
            this.isbn = isbn;
            return this;
        }

        public Builder category(String category) {
            this.category = category;
            return this;
        }

        public LibraryBook build() {
            return new LibraryBook(this);
        }
    }
}