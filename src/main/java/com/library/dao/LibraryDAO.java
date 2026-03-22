package com.library.dao;

public interface LibraryDAO {

    void issueBook(int memberId, int bookId);
    void returnBook(int memberId, int bookId);
    void viewAllBooks();
    void viewBooksByAuthor(int authorId);
}