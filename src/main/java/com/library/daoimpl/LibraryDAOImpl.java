package com.library.daoimpl;

import java.util.List;
import jakarta.persistence.*;

import com.library.dao.LibraryDAO;
import com.library.entity.*;
import com.library.util.JPAUtil;

public class LibraryDAOImpl implements LibraryDAO {

    public void issueBook(int memberId, int bookId) {

        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();

        Member m = em.find(Member.class, memberId);
        Book b = em.find(Book.class, bookId);

        m.getBooks().add(b);

        em.getTransaction().commit();
        em.close();
    }

    public void returnBook(int memberId, int bookId) {

        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();

        Member m = em.find(Member.class, memberId);
        Book b = em.find(Book.class, bookId);

        m.getBooks().remove(b);

        em.getTransaction().commit();
        em.close();
    }

    public void viewAllBooks() {

        EntityManager em = JPAUtil.getEntityManager();

        List<Book> list = em.createQuery("from Book", Book.class).getResultList();

        for (Book b : list) {
            System.out.println("Book: " + b.getTitle());
        }

        em.close();
    }

    public void viewBooksByAuthor(int authorId) {

        EntityManager em = JPAUtil.getEntityManager();

        Author a = em.find(Author.class, authorId);

        for (Book b : a.getBooks()) {
            System.out.println("Book: " + b.getTitle());
        }

        em.close();
    }
}