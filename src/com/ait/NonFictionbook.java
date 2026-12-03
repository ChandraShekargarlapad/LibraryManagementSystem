package com.ait;

public class NonFictionbook extends Book {
    private String subject;

    public NonFictionbook(String title, String author, int copiesAvailable, String subject) {
        super(title, author, copiesAvailable);
        this.subject = subject;
    }

    @Override
    public void displayDetails() {
        System.out.println("\nBook Type: Non-Fiction");
        super.displayDetails();
        System.out.println("Subject: " + subject);
    }
}

