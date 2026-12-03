package com.ait;

public class Library {
    private Book[] books;
    private int bookCount;

    public Library() {
        books = new Book[100];
        bookCount = 0;
    }

    public void addBook(Book book) {
        if (bookCount < books.length) {
            books[bookCount] = book;
            bookCount++;
            System.out.println(book.getTitle() + " added to the library.");
        } else {
            System.out.println("Library is full. Cannot add more books.");
        }
    }

    public void displayBooks() {
        if (bookCount == 0) {
            System.out.println("No books available in the library.");
            return;
        }

        for (int i = 0; i < bookCount; i++) {
            books[i].displayDetails();
        }
    }

    public Book searchBook(String title) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getTitle().equalsIgnoreCase(title)) {
                return books[i];
            }
        }
        return null;
    }
}
