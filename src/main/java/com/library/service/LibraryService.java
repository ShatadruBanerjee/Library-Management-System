package com.library.service;

import com.library.dao.*;
import com.library.daoimpl.*;

public class LibraryService {

    LibraryDAO dao = new LibraryDAOImpl();

    public void issueBook(int m, int b) { 
    	dao.issueBook(m, b); 
    }
    public void returnBook(int m, int b) { 
    	dao.returnBook(m, b); 
    }
    public void viewAllBooks() { 
    	dao.viewAllBooks(); 
    }
    public void viewBooksByAuthor(int a) { 
    	dao.viewBooksByAuthor(a); 
    }
}