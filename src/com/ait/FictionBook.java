package com.ait;

public class FictionBook extends Book {
    private String genre;

    public FictionBook(String title, String author, int copiesAvailable, String genre) {
        super(title, author, copiesAvailable);
        this.genre = genre;
    }

    @Override
    public void displayDetails() {
        System.out.println("\nBook Type: Fiction");
        super.displayDetails();
        System.out.println("Genre: " + genre);
    }
}
