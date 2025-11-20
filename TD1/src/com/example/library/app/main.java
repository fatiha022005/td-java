package com.example.library.app;

import com.example.library.model.Book;
import com.example.library.model.Member;
import com.example.library.service.LibraryService;

public class Main {
    public static void main(String[] args) {
        LibraryService library = new LibraryService();

        Book b1 = new Book("978-3-16-148410-0", "Java Basics", "Alice");
        Book b2 = new Book("978-1-23-456789-0", "Advanced Java", "Bob");

        Member m1 = new Member("M001", "Charlie", "charlie@example.com");
        Member m2 = new Member("M002", "Diana", "diana@example.com");

        library.addBook(b1);
        library.addBook(b2);

        library.addMember(m1);
        library.addMember(m2);

        System.out.println("Books:");
        for (Book book : library.getBooks()) {
            System.out.println(book);
        }

        System.out.println("Members:");
        for (Member member : library.getMembers()) {
            System.out.println(member);
        }
    }
}
