package com.ait;

public class User {
    private String name;
    private Book[] borrowedBooks;
    private int borrowedCount;

    public User(String name) {
        this.name = name;
        borrowedBooks = new Book[20];
        borrowedCount = 0;
    }

    public String getName() {
        return name;
    }

    public boolean borrowBook(Book book) {
        if (borrowedCount == borrowedBooks.length) {
            System.out.println("You cannot borrow any more books.");
            return false;
        }

        if (book.borrowBook()) {
            borrowedBooks[borrowedCount] = book;
            borrowedCount++;
            return true;
        }

        System.out.println("No copies of this book are available.");
        return false;
    }

    public boolean returnBook(String title) {
        for (int i = 0; i < borrowedCount; i++) {
            if (borrowedBooks[i].getTitle().equalsIgnoreCase(title)) {
                borrowedBooks[i].returnBook();

                for (int j = i; j < borrowedCount - 1; j++) {
                    borrowedBooks[j] = borrowedBooks[j + 1];
                }

                borrowedBooks[borrowedCount - 1] = null;
                borrowedCount--;
                return true;
            }
        }
        return false;
    }
}
