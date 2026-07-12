package com.library;

import com.library.config.HbmConfig;
import com.library.controller.*;
import com.library.dto.EventRegistrationDTO;
import com.library.enums.*;
import com.library.model.*;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class LibraryManagementApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        AuthorController authorController = new AuthorController();
        BookController bookController = new BookController();
        MemberController memberController = new MemberController();
        LibraryEventController eventController = new LibraryEventController();
        EventRegistrationController registrationController = new EventRegistrationController();

        while(true){
            System.out.println("--------------Library Management Ops------------");
            System.out.println("1. Insert Author");
            System.out.println("2. Get Author by Id");
            System.out.println("3. Get all Authors");
            System.out.println("4. Delete Author");
            System.out.println("5. Update Author");
            System.out.println("6. Insert Book");
            System.out.println("7. Get Book by Id");
            System.out.println("8. Get all Books");
            System.out.println("9. Delete Book");
            System.out.println("10. Update Book");
            System.out.println("11. Find Books by Author");
            System.out.println("12. Find Books Borrowed by Member");
            System.out.println("13. Filter Books by Genre / Status");
            System.out.println("14. Insert Member");
            System.out.println("15. Get Member by Id");
            System.out.println("16. Get all Members");
            System.out.println("17. Delete Member");
            System.out.println("18. Update Member");
            System.out.println("19. Insert Library Event");
            System.out.println("20. Get all Events");
            System.out.println("21. Delete Event");
            System.out.println("22. Register Member for Event");
            System.out.println("23. Get Event Registrations");
            System.out.println("24. Get No Show Members");
            System.out.println("0. To Exit");
            System.out.println("-----------------------------------------------");

            int input = sc.nextInt();

            if(input == 0){
                System.out.println("Exiting..");
                break;
            }
            switch(input){
                case 1 -> {
                    System.out.println("--------Insert Author----------");
                    try {
                        Author author = new Author();
                        author.setName("J K Rowling");
                        author.setCountry("United Kingdom");
                        author = authorController.save(author);
                        System.out.println("Author Inserted in DB");
                        System.out.println("Final Saved Author:");
                        System.out.println(author);
                    }
                    catch(RuntimeException e){
                        System.out.println("Insert op could not go thru " + e.getMessage());
                    }
                }

                case 2 -> {
                    System.out.println("---Author by ID---");
                    int id = sc.nextInt();
                    Author author = authorController.findById(id);
                    if(author == null)
                        System.out.println("Author not found...");
                    else{
                        System.out.println("Author fetched for id " + id);
                        System.out.println(author);
                    }
                }

                case 3 -> {
                    System.out.println("---All Authors---");
                    List<Author> list = authorController.findAll();
                    if(list.isEmpty())
                        System.out.println("No authors found...");
                    list.forEach(System.out::println);
                }

                case 4 -> {
                    System.out.println("Enter author id to delete");
                    int id = sc.nextInt();
                    try {
                        authorController.delete(id);
                        System.out.println("Author deleted");
                    }
                    catch(RuntimeException e){
                        System.out.println("Could not delete author: " + e.getMessage());
                    }
                }

                case 5 -> {
                    System.out.println("Enter author id to update");
                    int id = sc.nextInt();
                    Author author = authorController.findById(id);
                    if(author == null){
                        System.out.println("Author not found...");
                        break;
                    }
                    sc.nextLine();
                    System.out.println("Enter updated name");
                    String name = sc.nextLine();
                    System.out.println("Enter updated country");
                    String country = sc.nextLine();
                    author = authorController.update(author,name,country);
                    System.out.println("Author updated");
                    System.out.println(author);
                }

                case 6 -> {
                    System.out.println("--------Insert Book----------");
                    try {
                        Book book = new Book();
                        book.setTitle("Harry Potter");
                        book.setGenre(Genre.FICTION);
                        book.setStatus(BookStatus.AVAILABLE);
                        book.setPublishedYear(1997);
                        Author author = authorController.findById(1);
                        book.setAuthor(author);
                        book = bookController.save(book);
                        System.out.println("Book Inserted in DB");
                        System.out.println("Final Saved Book:");
                        System.out.println(book);
                    }
                    catch(RuntimeException e){
                        System.out.println("Insert op could not go thru " + e.getMessage());
                    }
                }

                case 7 -> {
                    System.out.println("---Book by ID---");
                    int id = sc.nextInt();
                    Book book = bookController.findById(id);
                    if(book == null)
                        System.out.println("Book not found...");
                    else{
                        System.out.println("Book fetched for id " + id);
                        System.out.println(book);
                    }
                }

                case 8 -> {
                    System.out.println("---All Books---");
                    List<Book> list = bookController.findAll();
                    if(list.isEmpty())
                        System.out.println("No books found...");
                    list.forEach(System.out::println);
                }

                case 9 -> {
                    System.out.println("Enter book id to delete");
                    int id = sc.nextInt();
                    try {
                        bookController.delete(id);
                        System.out.println("Book deleted");
                    }
                    catch(RuntimeException e){
                        System.out.println("Could not delete book: " + e.getMessage());
                    }
                }

                case 10 -> {
                    System.out.println("Enter id of book to update");
                    int id = sc.nextInt();
                    Book book = bookController.findById(id);
                    System.out.println("Current Book:");
                    System.out.println(book);
                    sc.nextLine();
                    System.out.println("Enter updated title");
                    String title = sc.nextLine();
                    System.out.println("Allowed Genre values");
                    Arrays.stream(Genre.values()).forEach(System.out::println);
                    String genre = sc.nextLine();
                    System.out.println("Allowed Status values");
                    Arrays.stream(BookStatus.values()).forEach(System.out::println);
                    String status = sc.nextLine();
                    System.out.println("Enter published year");
                    int year = sc.nextInt();
                    book = bookController.update(book,title,genre,status,year);
                    System.out.println("Book updated");
                    System.out.println(book);
                }
                case 11 -> {
                    System.out.println("Enter author id: ");
                    int authorId = sc.nextInt();
                    List<Book> list = bookController.findBooksByAuthor(authorId);
                    if(list.isEmpty())
                        System.out.println("No books found for this author...");
                    list.forEach(System.out::println);
                }

                case 12 -> {
                    System.out.println("Enter member id: ");
                    int memberId = sc.nextInt();
                    List<Book> list = bookController.findBooksBorrowedByMember(memberId);
                    if(list.isEmpty())
                        System.out.println("No books borrowed by this member...");
                    list.forEach(System.out::println);
                }

                case 13 -> {
                    System.out.println("Filtering books by Genre and Status");
                    System.out.println("Allowed Genre values");
                    Arrays.stream(Genre.values()).forEach(System.out::println);
                    System.out.println("Allowed Status values");
                    Arrays.stream(BookStatus.values()).forEach(System.out::println);
                    List<Book> list = bookController.filterBooks(Genre.FICTION, BookStatus.AVAILABLE);
                    if(list.isEmpty())
                        System.out.println("No books found...");
                    list.forEach(System.out::println);
                }

                case 14 -> {
                    System.out.println("--------Insert Member----------");
                    try {
                        Member member = new Member();
                        member.setName("Pranav");
                        member.setEmail("pranav@gmail.com");
                        member.setMembershipType(MembershipType.PREMIUM);
                        member = memberController.save(member);
                        System.out.println("Member Inserted in DB");
                        System.out.println("Final Saved Member:");
                        System.out.println(member);
                    }
                    catch(RuntimeException e){
                        System.out.println("Insert op could not go thru " + e.getMessage());
                    }
                }

                case 15 -> {
                    System.out.println("---Member by ID---");
                    int id = sc.nextInt();
                    Member member = memberController.findById(id);
                    if(member == null)
                        System.out.println("Member not found...");
                    else{
                        System.out.println("Member fetched for id " + id);
                        System.out.println(member);
                    }
                }

                case 16 -> {
                    System.out.println("---All Members---");
                    List<Member> list = memberController.findAll();
                    if(list.isEmpty())
                        System.out.println("No members found...");
                    list.forEach(System.out::println);
                }

                case 17 -> {
                    System.out.println("Enter member id to delete");
                    int id = sc.nextInt();
                    try {
                        memberController.delete(id);
                        System.out.println("Member deleted");
                    }
                    catch(RuntimeException e){
                        System.out.println("Could not delete member: " + e.getMessage());
                    }
                }

                case 18 -> {
                    System.out.println("Enter id of member to update");
                    int id = sc.nextInt();
                    Member member = memberController.findById(id);
                    System.out.println("Current Member:");
                    System.out.println(member);
                    sc.nextLine();
                    System.out.println("Enter updated name");
                    String name = sc.nextLine();
                    System.out.println("Enter updated email");
                    String email = sc.nextLine();
                    System.out.println("Allowed Membership values");
                    Arrays.stream(MembershipType.values()).forEach(System.out::println);
                    String membershipType = sc.nextLine();
                    member = memberController.update(member,name,email,membershipType);
                    System.out.println("Member updated");
                    System.out.println(member);
                }
                case 19 -> {
                    System.out.println("--------Insert Library Event----------");
                    try {
                        LibraryEvent event = new LibraryEvent();
                        event.setTitle("Author Talk");
                        event.setEventDate(Instant.now());
                        event.setEventType(EventType.AUTHOR_TALK);
                        event = eventController.save(event);
                        System.out.println("Event Inserted in DB");
                        System.out.println("Final Saved Event:");
                        System.out.println(event);
                    }
                    catch(RuntimeException e){
                        System.out.println("Insert op could not go thru " + e.getMessage());
                    }
                }

                case 20 -> {
                    System.out.println("---All Library Events---");
                    List<LibraryEvent> list = eventController.findAll();
                    if(list.isEmpty())
                        System.out.println("No events found...");
                    list.forEach(System.out::println);
                }

                case 21 -> {
                    System.out.println("Enter event id to delete");
                    int id = sc.nextInt();
                    try {
                        eventController.delete(id);
                        System.out.println("Event deleted");
                    }
                    catch(RuntimeException e){
                        System.out.println("Could not delete event: " + e.getMessage());
                    }
                }

                case 22 -> {
                    System.out.println("--------Event Registration----------");
                    try {
                        EventRegistration registration = new EventRegistration();
                        System.out.println("Enter member id");
                        int memberId = sc.nextInt();
                        System.out.println("Enter event id");
                        int eventId = sc.nextInt();
                        registration.setMember(memberController.findById(memberId));
                        registration.setEvent(eventController.findById(eventId));
                        registration.setAttendanceStatus(AttendanceStatus.REGISTERED);
                        registration = registrationController.save(registration);
                        System.out.println("Member Registered for Event");
                        System.out.println("Final Registration:");
                        System.out.println(registration);
                    }
                    catch(RuntimeException e){
                        System.out.println("Registration failed " + e.getMessage());
                    }
                }

                case 23 -> {
                    System.out.println("Enter event id");
                    int eventId = sc.nextInt();
                    List<EventRegistrationDTO> list =
                            registrationController.findRegistrationsForEvent(eventId);
                    if(list.isEmpty())
                        System.out.println("No registrations found for this event...");
                    list.forEach(System.out::println);
                }

                case 24 -> {
                    System.out.println("Enter event id");
                    int eventId = sc.nextInt();
                    List<Member> list =
                            registrationController.findNoShowsForEvent(eventId);
                    if(list.isEmpty())
                        System.out.println("No no-show members found...");
                    list.forEach(System.out::println);
                }
            }
        }
        HbmConfig.closeFactory();
        sc.close();
    }
}