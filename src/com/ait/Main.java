package com.ait;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Library library = new Library();
        User[] users = new User[100];
        int userCount = 0;
        int choice = 0;

        do {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book by Title");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
                continue;
            }
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("\n--- Add Book ---");
                    System.out.print("Enter book type (1 for Fiction, 2 for Non-Fiction): ");
                    int type = sc.nextInt();
                    sc.nextLine();

                    if (type != 1 && type != 2) {
                        System.out.println("Invalid book type.");
                        break;
                    }

                    System.out.print("Enter book title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter book author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter number of copies: ");
                    int copies = sc.nextInt();
                    sc.nextLine();

                    if (copies <= 0) {
                        System.out.println("Number of copies must be greater than zero.");
                        break;
                    }

                    Book book;

                    if (type == 1) {
                        System.out.print("Enter genre: ");
                        String genre = sc.nextLine();
                        book = new FictionBook(title, author, copies, genre);
                    } else {
                        System.out.print("Enter subject: ");
                        String subject = sc.nextLine();
                        book = new NonFictionbook(title, author, copies, subject);
                    }

                    library.addBook(book);
                    break;

                case 2:
                    System.out.println("\n--- Display All Books ---");
                    library.displayBooks();
                    break;

                case 3:
                    System.out.println("\n--- Search Book ---");
                    System.out.print("Enter book title: ");
                    title = sc.nextLine();

                    book = library.searchBook(title);

                    if (book != null) {
                        System.out.println("Book found.");
                        book.displayDetails();
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 4:
                    System.out.println("\n--- Borrow Book ---");
                    System.out.print("Enter your name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter book title to borrow: ");
                    title = sc.nextLine();

                    book = library.searchBook(title);

                    if (book == null) {
                        System.out.println("Book not found.");
                        break;
                    }

                    User currentUser = null;

                    for (int i = 0; i < userCount; i++) {
                        if (users[i].getName().equalsIgnoreCase(name)) {
                            currentUser = users[i];
                            break;
                        }
                    }

                    if (currentUser == null) {
                        if (userCount == users.length) {
                            System.out.println("User limit reached.");
                            break;
                        }

                        currentUser = new User(name);
                        users[userCount] = currentUser;
                        userCount++;
                    }

                    if (currentUser.borrowBook(book)) {
                        System.out.println(name + " borrowed " + title + ".");
                    }
                    break;

                case 5:
                    System.out.println("\n--- Return Book ---");
                    System.out.print("Enter your name: ");
                    name = sc.nextLine();

                    System.out.print("Enter book title to return: ");
                    title = sc.nextLine();

                    currentUser = null;

                    for (int i = 0; i < userCount; i++) {
                        if (users[i].getName().equalsIgnoreCase(name)) {
                            currentUser = users[i];
                            break;
                        }
                    }

                    if (currentUser != null && currentUser.returnBook(title)) {
                        System.out.println(name + " returned " + title + ".");
                    } else {
                        System.out.println("This user has not borrowed that book.");
                    }
                    break;

                case 6:
                    System.out.println("Thank you for using Library Management System.");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
